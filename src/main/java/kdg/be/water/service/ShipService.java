package kdg.be.water.service;

import jakarta.transaction.Transactional;
import kdg.be.water.controller.dto.HandelingenDto;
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
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ShipService {

    private final RestTemplate restTemplate;
    private final ShipRepository shipRepository;
    private final BunkerRepository bunkerRepository;
    private final InspectionRepository inspectionRepository;

    @Autowired
    public ShipService(RestTemplate restTemplate, ShipRepository shipRepository, BunkerRepository bunkerRepository, InspectionRepository inspectionRepository) {
        this.restTemplate = restTemplate;
        this.shipRepository = shipRepository;
        this.bunkerRepository = bunkerRepository;
        this.inspectionRepository = inspectionRepository;
    }

    public String fetchOrderDetails(ShipDto shipInfo) {
        Ship ship = shipInfo.toSource();
        shipRepository.save(ship);
        inspectionRepository.save(new InspectionOperation(ship));
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        bunkerRepository.save(new BunkerOperation(ship, lastDate.plusHours(4)));
        ResponseEntity<PurchaseOrderDto> response = getPurchaseOrderFromServer(shipInfo.getOrderNumber());
        if (response == null || response.getStatusCode() != HttpStatus.OK) {
            ship.setOrderId(null);
            return "Order not found";
        } else {
            ship.setOrderId(Objects.requireNonNull(response.getBody()).getPurchaseOrderId());
            return "Order details fetched for ship: " + shipInfo.getName();
        }
    }

    public List<ShipDto> getShips() {
        return shipRepository.findAll().stream().map(ShipDto::fromSource).toList();
    }

    public HandelingenDto getShipsHandelingen(String shipName) {
        Ship ship = shipRepository.findByName(shipName);
        if (ship == null) {
            return new HandelingenDto();
        }
        BunkerOperation bunkerOperation = bunkerRepository.findByShip_ShipId(ship.getShipId());
        InspectionOperation inspectionOperation = inspectionRepository.findByShip_ShipId(ship.getShipId());
        return new HandelingenDto(bunkerOperation != null, inspectionOperation != null, ship.isOrderCompleted());
    }

    public static ResponseEntity<PurchaseOrderDto> getPurchaseOrderFromServer(int orderNumber) {
        final int MAX_RETRIES = 3;
        final int RETRY_DELAY_MS = 2000;
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:8081/api/purchaseorder/orderByNumber?orderNumber=" + orderNumber;
        int attempt = 0;
        while (attempt < MAX_RETRIES) {
            try {
                return restTemplate.getForEntity(url, PurchaseOrderDto.class);
            } catch (ResourceAccessException | HttpServerErrorException e) {
                attempt++;
                System.out.println("Connection failed, retrying... attempt: " + attempt);
                if (attempt == MAX_RETRIES) {
                    System.out.println("Connection failed after " + MAX_RETRIES + " attempts");
                    ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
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

