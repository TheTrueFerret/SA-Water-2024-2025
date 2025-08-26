package kdg.be.water.service;

import kdg.be.water.controller.dto.HandelingenDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.domain.Ship;
import kdg.be.water.repository.BunkerRepository;
import kdg.be.water.repository.InspectionRepository;
import kdg.be.water.repository.ShipRepository;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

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
        Ship ship = shipRepository.findByNameAndTime(shipName, LocalDateTime.now().minusHours(2), LocalDateTime.now().plusHours(2));
        if (ship == null) {
            LOGGER.fine("Ship with name:" + shipName + " not found in our port.\n");
            throw new NotFoundException("Ship with name:" + shipName + " not found in our port.\n");
        }

        BunkerOperation bunkerOperation = bunkerRepository.findByShip_ShipId(ship.getShipId());
        InspectionOperation inspectionOperation = inspectionRepository.findByShip_ShipId(ship.getShipId());
        if (bunkerOperation == null) {
            LOGGER.fine("Bunker operation not found for ship: " + shipName);
            throw new NotFoundException("Bunker operation not found for ship: " + shipName);
        }
        if (inspectionOperation == null) {
            LOGGER.fine("Inspection operation not found for ship: " + shipName);
            throw new NotFoundException("Inspection operation not found for ship: " + shipName);
        }
        LOGGER.info("Retrieved operation statuses for ship " + shipName);
        String sb = "Ship: " + ship.getName() + "\n" +
                "Bunkering: " + (bunkerOperation.isCompleted() ? "Completed" : "In Progress") + "\n" +
                "Inspection: " + (inspectionOperation.isCompleted() ? "Completed" : "In Progress") + "\n" +
                "Loading: " + (ship.isOrderCompleted() ? "Completed" : "In Progress") + "\n";
        return new HandelingenDto(ship.getName(), bunkerOperation.isCompleted(), inspectionOperation.isCompleted(), ship.isOrderCompleted(), sb);
    }

    public boolean completeInspectionOperation(String shipName) {
        Ship ship = shipRepository.findByName(shipName);
        if (ship == null) {
            LOGGER.fine("Ship with name:" + shipName + " not found in our port.\n");
            throw new NotFoundException("Ship with name:" + shipName + " not found in our port.\n");
        }
        InspectionOperation operation = inspectionRepository.findByShip_ShipId(ship.getShipId());
        if (operation == null) {
            LOGGER.fine("Inspection operation not found for ship: " + shipName);
            throw new NotFoundException("No operation found for ship: " + shipName);
        }

        operation.setCompleted(true);
        inspectionRepository.save(operation);
        LOGGER.info("Updated an inspectionOperation to Completed.");
        return true;
    }

    public Collection<InspectionOperation> getOpenInspectionOperations() {
        Collection<InspectionOperation> inspectionOperations = inspectionRepository.findAllByIsCompletedFalse();
        if (inspectionOperations.isEmpty()) {
            LOGGER.fine("Cannot find any open inspection operations.");
            throw new NotFoundException("Cannot find any open inspection operations.");
        }
        LOGGER.log(Level.INFO, "Getting all Open InspectionOperations.");
        return inspectionOperations;
    }

    public Collection<InspectionOperation> getClosedInspectionOperations() {
        Collection<InspectionOperation> inspectionOperations = inspectionRepository.findAllByIsCompletedTrue();
        if (inspectionOperations.isEmpty()) {
            LOGGER.fine("Cannot find any open inspection operations");
            throw new NotFoundException("Cannot find any open inspection operations.");
        }
        LOGGER.log(Level.INFO, "Getting all Closed inspectionOperations.");
        return inspectionOperations;
    }
}
