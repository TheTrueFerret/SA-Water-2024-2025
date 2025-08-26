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
        return ResponseEntity.ok(inspectionService.getShipsHandelingen(shipName));
    }

    @GetMapping("/openInspections")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<Collection<InspectionOperation>> getOpenInspectionOperations() {
        return ResponseEntity.ok(inspectionService.getOpenInspectionOperations());
    }

    @GetMapping("/closedInspections")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<Collection<InspectionOperation>> getClosedInspectionOperations() {
        return ResponseEntity.ok(inspectionService.getClosedInspectionOperations());
    }

    @GetMapping("/completeInspection")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<String> completeInspection(@RequestParam String shipName) {
        inspectionService.completeInspectionOperation(shipName);
        return ResponseEntity.ok("Inspection operation completed for ship: " + shipName);
    }
}
