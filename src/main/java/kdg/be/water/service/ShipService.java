package kdg.be.water.service;

import jakarta.servlet.UnavailableException;
import kdg.be.water.controller.dto.ShipDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.controller.dto.PurchaseOrderDto;
import kdg.be.water.domain.Ship;
import kdg.be.water.repository.BunkerRepository;
import kdg.be.water.repository.InspectionRepository;
import kdg.be.water.repository.ShipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.webjars.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class ShipService {

    private final ShipRepository shipRepository;
    private final BunkerRepository bunkerRepository;
    private final InspectionRepository inspectionRepository;
    private final Logger LOGGER = Logger.getLogger(ShipService.class.getName());

    @Autowired
    public ShipService(ShipRepository shipRepository, BunkerRepository bunkerRepository, InspectionRepository inspectionRepository) {
        this.shipRepository = shipRepository;
        this.bunkerRepository = bunkerRepository;
        this.inspectionRepository = inspectionRepository;
    }

    public String fetchOrderDetails(ShipDto shipInfo) {
        Ship ship = shipInfo.toSource();
        if (shipRepository.findByName(shipInfo.getName()) != null) {
            shipRepository.save(ship);
            return "Ship updated: " + shipInfo.getName();
        }
        shipRepository.save(ship);
        inspectionRepository.save(new InspectionOperation(ship));
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        bunkerRepository.save(new BunkerOperation(ship, lastDate.plusHours(4)));
        ResponseEntity<PurchaseOrderDto> response = getFromServer("http://localhost:8081/api/purchaseorders/" + shipInfo.getOrderNumber(), PurchaseOrderDto.class);
        if (response == null || response.getStatusCode() != HttpStatus.OK) {
            LOGGER.log(Level.WARNING, "response is not OK or null");
            ship.setOrderId(null);
            shipRepository.save(ship);
            throw new NotFoundException("Order not found for boat:" + ship.getName());
        } else {
            ship.setOrderId(Objects.requireNonNull(response.getBody()).getreferenceUUID());
            ship.setOrderNumber(Integer.parseInt(Objects.requireNonNull(response.getBody()).getpoNumber()));
            shipRepository.save(ship);
            return "Order details fetched for ship: " + shipInfo.getName();
        }
    }

    public List<ShipDto> getShips() {
        List<ShipDto> shipDtos = shipRepository.findAll().stream().map(ShipDto::fromSource).toList();
        if (shipDtos.isEmpty()) {
            LOGGER.info("No ships where found");
            throw new NotFoundException("No ships where found");
        }
        return shipDtos;
    }

    //TODO: Fix zodat het meer informatie meegeft over het laden van het schip, en remove ResponseEntity
    public ResponseEntity<Boolean> isLoading(String shipName) throws UnavailableException {
        Ship ship = shipRepository.findByName(shipName);
        if (ship != null) {
            ResponseEntity<Boolean> response = getFromServer("http://localhost:8081/api/purchaseorders/isComplete/" + ship.getOrderNumber(), Boolean.class);
            if (response == null || response.getStatusCode() != HttpStatus.OK) {
                LOGGER.info("Service is currently unavailable");
                throw new UnavailableException("Service is currently unavailable");
            } else {
                ship.setOrderCompleted(Objects.requireNonNull(response.getBody()));
                shipRepository.save(ship);
                LOGGER.info("Setting Order to Completed because Purchase Order at the Warehouse is Complete");
                return response;
            }
        }
        throw new NotFoundException("Ship with name: " + shipName + " not found");
    }

    public static <E> ResponseEntity<E> getFromServer(String url, Class<E> responseType) {
        final int MAX_RETRIES = 3;
        final int RETRY_DELAY_MS = 2000;
        RestTemplate restTemplate = new RestTemplate();
        int attempt = 0;
        while (attempt < MAX_RETRIES) {
            try {
                return restTemplate.getForEntity(url, responseType);
            } catch (HttpClientErrorException e) {
                if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                    System.out.println("Resource not found: " + url);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
                }
                throw e;
            } catch (ResourceAccessException | HttpServerErrorException e) {
                attempt++;
                System.out.println("Connection failed, retrying... attempt: " + attempt);
                if (attempt == MAX_RETRIES) {
                    System.out.println("Connection failed after " + MAX_RETRIES + " attempts");
                    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
                }
                try {
                    Thread.sleep(RETRY_DELAY_MS);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return null;
    }
}