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

    private final BunkerService bunkerService;

    public BunkerController(BunkerService bunkerService) {
        this.bunkerService = bunkerService;
    }

    @GetMapping("/bunkerList")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<List<BunkerOperation>> getDailyBunkerOperations() {
        return ResponseEntity.ok(bunkerService.getTodaysBunkerList());
    }

    //TODO: Hier ook ff fixen dat het juist de data teruggeeft
    @GetMapping("/bunkerCompleted")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<String> getCompletedBunkerOperations(@RequestParam String shipName) {
        bunkerService.completeBunkerOperation(shipName);
        return ResponseEntity.ok("Bunker operation completed for ship: " + shipName);
    }
}
