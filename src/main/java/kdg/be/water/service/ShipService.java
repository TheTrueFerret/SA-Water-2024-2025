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
        String url = "http://localhost:8081/api/purchaseorder/orderByNumber?orderNumber=" + shipInfo.getOrderNumber();
        ResponseEntity<PurchaseOrderDto> response = restTemplate.getForEntity(url, PurchaseOrderDto.class);
        PurchaseOrderDto body = response.getBody();
        if (response.getStatusCode() != HttpStatus.OK) {
            ship.setOrderId(body.getPurchaseOrderId());
            return "Order details could not be fetched";
        }
        return "Order details fetched for ship: " + response.getBody();
    }

    @Transactional
    public List<BunkerOperation> getTodaysBunkerList() {
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        List<BunkerOperation> bunkerList = bunkerRepository.findForToday(LocalDateTime.now().minusHours(12), LocalDateTime.now().plusHours(12));
        for (int i = 0; i < bunkerList.size(); i++) {
            bunkerList.get(i).setBunkerDate(lastDate.plusHours(i * 4));
        }
        bunkerList.forEach(bunkerOperation -> bunkerRepository.update(bunkerOperation.getBunkerDate(), bunkerOperation.getBunkerOperationId()));
        return bunkerList.stream().limit(5).toList();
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
        return new HandelingenDto(bunkerOperation != null, inspectionOperation != null,ship.isOrderCompleted());
    }
}
