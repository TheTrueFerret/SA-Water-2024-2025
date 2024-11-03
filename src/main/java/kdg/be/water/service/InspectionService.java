package kdg.be.water.service;

import kdg.be.water.controller.dto.HandelingenDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.domain.Ship;
import kdg.be.water.repository.BunkerRepository;
import kdg.be.water.repository.InspectionRepository;
import kdg.be.water.repository.ShipRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class InspectionService {

    private final InspectionRepository inspectionRepository;
    private final ShipRepository shipRepository;
    private final BunkerRepository bunkerRepository;
    private final Logger LOGGER = Logger.getLogger(InspectionService.class.getName());

    public InspectionService(InspectionRepository inspectionRepository, ShipRepository shipRepository, BunkerRepository bunkerRepository) {
        this.inspectionRepository = inspectionRepository;
        this.shipRepository = shipRepository;
        this.bunkerRepository = bunkerRepository;
    }

    public HandelingenDto getShipsHandelingen(String shipName) {
        Ship ship = shipRepository.findByNameAndTime(shipName, LocalDateTime.now().minusHours(6), LocalDateTime.now().plusHours(6));
        StringBuilder sb = new StringBuilder();
        if (ship == null) {
            sb.append("Ship with name ").append(shipName).append(" not found in our port.\n");
            return new HandelingenDto(sb.toString(),shipName);
        }
        BunkerOperation bunkerOperation = bunkerRepository.findByShip_ShipId(ship.getShipId());
        InspectionOperation inspectionOperation = inspectionRepository.findByShip_ShipId(ship.getShipId());
        if (bunkerOperation == null) {
            sb.append("Bunker operation not found for ship: ").append(shipName).append("\n");
            return new HandelingenDto(sb.toString(),ship.getName());
        }
        if (inspectionOperation == null) {
            sb.append("Inspection operation not found for ship: ").append(shipName).append("\n");
            return new HandelingenDto(sb.toString(),ship.getName());
        }
        sb.append("Ship: ").append(ship.getName()).append("\n");
        sb.append("Bunkering: ").append(bunkerOperation.isCompleted() ? "Completed" : "In Progress").append("\n");
        sb.append("Inspection: ").append(inspectionOperation.isCompleted() ? "Completed" : "In Progress").append("\n");
        sb.append("Loading: ").append(ship.isOrderCompleted() ? "Completed" : "In Progress").append("\n");
        return new HandelingenDto(ship.getName(),bunkerOperation.isCompleted(), inspectionOperation.isCompleted(), ship.isOrderCompleted(),sb.toString());
    }

    public boolean completeInspectionOperation(String shipName) {
        Ship ship = shipRepository.findByName(shipName);
        if (ship == null) {
            LOGGER.log(Level.WARNING, "cannot find ship by shipName: {0}", shipName);
            return false;
        }
        InspectionOperation operation = inspectionRepository.findByShip_ShipId(ship.getShipId());
        if (operation != null) {
            operation.setCompleted(true);
            inspectionRepository.save(operation);
            LOGGER.log(Level.INFO, "updated an inspectionOperation to Completed");
            return true;
        }
        LOGGER.log(Level.WARNING, "cannot find operation by ship");
        return false;
    }

    public Collection<InspectionOperation> getOpenInspectionOperations() {
        Collection<InspectionOperation> inspectionOperations = inspectionRepository.findAllByIsCompletedFalse();
        if (inspectionOperations.isEmpty()) {
           LOGGER.log(Level.WARNING, "cannot find any open inspection operations");
        }
        LOGGER.log(Level.INFO, "getting all Open InspectionOperations");
        return inspectionOperations;
    }

    public Collection<InspectionOperation> getClosedInspectionOperations() {
        Collection<InspectionOperation> inspectionOperations = inspectionRepository.findAllByIsCompletedTrue();
        if (inspectionOperations.isEmpty()) {
            LOGGER.log(Level.WARNING, "cannot find any open inspection operations");
        }
        LOGGER.log(Level.INFO, "getting all Closed inspectionOperations");
        return inspectionOperations;
    }
}
