package kdg.be.water.controller.api;

import kdg.be.water.controller.dto.ShipDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.service.ShipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ship")
public class ShipController {

    private final ShipService shipService;

    public ShipController(ShipService shipService) {
        this.shipService = shipService;
    }

    @PostMapping("/arrival")
    public ResponseEntity<String> handleArrival(@RequestParam String name, @RequestParam int orderNumber) {
        ShipDto shipInfo = new ShipDto(name, orderNumber);
        String response = shipService.fetchOrderDetails(shipInfo);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/bunkerList")
    public ResponseEntity<List<BunkerOperation>> getBunkerList() {
        List<BunkerOperation> bunkerList = shipService.getTodaysBunkerList();
        return new ResponseEntity<>(bunkerList, HttpStatus.OK);
    }
}
