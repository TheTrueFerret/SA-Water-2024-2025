package kdg.be.water.controller.api;

import jakarta.servlet.UnavailableException;
import kdg.be.water.controller.dto.ShipDto;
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

    @PostMapping("/arrival")
    @PreAuthorize("hasAuthority('BOAT')")
    public ResponseEntity<String> handleArrival(@RequestParam String name, @RequestParam int orderNumber) {
        return ResponseEntity.ok(shipService.fetchOrderDetails(new ShipDto(name, orderNumber)));
    }

    @GetMapping("/shipList")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<ShipDto>> getShipList() {
        return ResponseEntity.ok(shipService.getShips());
    }

    @GetMapping("/isLoading")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<Boolean> isLoading(@RequestParam String shipName) throws UnavailableException {
        return ResponseEntity.ok(shipService.isLoading(shipName));
    }
}