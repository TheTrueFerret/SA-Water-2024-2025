package kdg.be.water.controller.api;

import kdg.be.water.controller.dto.ShipDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.service.ShipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/secured/api/ship")
public class ShipController {

    private final ShipService shipService;

    public ShipController(ShipService shipService) {
        this.shipService = shipService;
    }

    @PostMapping("/BOAT/arrival")
    @PreAuthorize("hasRole('BOAT')")
    public ResponseEntity<String> handleArrival(@RequestParam String name, @RequestParam int orderNumber) {
        ShipDto shipInfo = new ShipDto(name, orderNumber);
        String response = shipService.fetchOrderDetails(shipInfo);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/test")
    @PreAuthorize("hasRole('BOAT')")
    public ResponseEntity<?> test() {
        return new ResponseEntity<>("Test", HttpStatus.OK);
    }

    @GetMapping("/MGMT/bunkerList")
    @PreAuthorize("hasRole('MGMT')")
    public ResponseEntity<List<BunkerOperation>> getBunkerList() {
        List<BunkerOperation> bunkerList = shipService.getTodaysBunkerList();
        return new ResponseEntity<>(bunkerList, HttpStatus.OK);
    }

    @GetMapping("ADMIN/shipList")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ShipDto>> getShipList() {
        List<ShipDto> shipList = shipService.getShips();
        return new ResponseEntity<>(shipList, HttpStatus.OK);
    }
}
