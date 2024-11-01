package kdg.be.water.controller.api;

import kdg.be.water.controller.dto.HandelingenDto;
import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.service.InspectionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/secured/api/inspection")

public class InspectionController {

    private final InspectionService inspectionService;

    public InspectionController(InspectionService inspectionService) {
        this.inspectionService = inspectionService;
    }


    @GetMapping("/handelingen")
    @PreAuthorize("hasAuthority('BOAT')")
    public ResponseEntity<HandelingenDto> handelingen(@RequestParam String shipName) {
        HandelingenDto handelingen = inspectionService.getShipsHandelingen(shipName);
        return new ResponseEntity<HandelingenDto>(handelingen, HttpStatus.OK);
    }

    @GetMapping("/openInspections")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<Collection<InspectionOperation>> getOpenInspectionOperations() {
        Collection<InspectionOperation> openOperations = inspectionService.getOpenInspectionOperations();
        return new ResponseEntity<>(openOperations, HttpStatus.OK);
    }

    @GetMapping("/closedInspections")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<Collection<InspectionOperation>> getClosedInspectionOperations() {
        Collection<InspectionOperation> closedOperations = inspectionService.getClosedInspectionOperations();
        return new ResponseEntity<>(closedOperations, HttpStatus.OK);
    }


    @GetMapping("/completeInspection")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<?> completeInspection(@RequestParam String shipName) {
        if (!inspectionService.completeInspectionOperation(shipName)) {
            return new ResponseEntity<>("Inspection operation not found for ship: " + shipName, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Inspection operation completed for ship: " + shipName, HttpStatus.OK);
    }
}
