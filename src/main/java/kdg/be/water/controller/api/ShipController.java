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
        ShipDto shipInfo = new ShipDto(name, orderNumber);
        String response = shipService.fetchOrderDetails(shipInfo);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/test")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> test() {
        return new ResponseEntity<>("Test", HttpStatus.OK);
    }

    @GetMapping("/shipList")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<ShipDto>> getShipList() {
        List<ShipDto> shipList = shipService.getShips();
        return new ResponseEntity<>(shipList, HttpStatus.OK);
    }

    @GetMapping("/isLoading")
    @PreAuthorize("hasAuthority('MGMT')")
    public ResponseEntity<?> isLoading(@RequestParam String shipName) throws UnavailableException {
        shipService.isLoading(shipName);
        return new ResponseEntity<>(shipService.isLoading(shipName), HttpStatus.OK);
    }
}