package kdg.be.water.controller.api;

import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.service.BunkerService;
import kdg.be.water.service.ShipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/secured/api/bunker")
public class BunkerController {

    private final ShipService shipService;
    private final BunkerService bunkerService;

    public BunkerController(ShipService shipService, BunkerService bunkerService) {
        this.shipService = shipService;
        this.bunkerService = bunkerService;
    }

    @GetMapping("/bunkerList")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<List<BunkerOperation>> getDailyBunkerOperations() {
        List<BunkerOperation> dailyOperations = bunkerService.getTodaysBunkerList();
        return new ResponseEntity<>(dailyOperations, HttpStatus.OK);
    }

    @GetMapping("/bunkerCompleted")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<?> getCompletedBunkerOperations(@RequestParam String shipName) {
        if (!bunkerService.completeBunkerOperation(shipName)) {
            return new ResponseEntity<>("Bunker operation not found for ship: " + shipName, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Bunker operation completed for ship: " + shipName, HttpStatus.OK);
    }
}
