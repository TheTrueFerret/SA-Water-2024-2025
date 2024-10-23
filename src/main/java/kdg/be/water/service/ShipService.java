package kdg.be.water.service;

import jakarta.transaction.Transactional;
import kdg.be.water.controller.dto.ShipDto;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.domain.Ship;
import kdg.be.water.repository.BunkerRepository;
import kdg.be.water.repository.InspectionRepository;
import kdg.be.water.repository.ShipRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShipService {

    private final ShipRepository shipRepository;
    private final BunkerRepository bunkerRepository;
    private final InspectionRepository inspectionRepository;

    public ShipService(ShipRepository shipRepository, BunkerRepository bunkerRepository, InspectionRepository inspectionRepository) {
        this.shipRepository = shipRepository;
        this.bunkerRepository = bunkerRepository;
        this.inspectionRepository = inspectionRepository;
    }

    public String fetchOrderDetails(ShipDto shipInfo) {
        Ship ship = shipInfo.toSource();
        shipRepository.save(ship);
        inspectionRepository.save(new InspectionOperation(ship));
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        bunkerRepository.save(new BunkerOperation(ship, lastDate.plusHours(4)));
        return "Order details fetched for ship: " + shipInfo.getName();
    }

    @Transactional
    public List<BunkerOperation> getTodaysBunkerList() {
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        List<BunkerOperation> bunkerList = bunkerRepository.findForToday(LocalDateTime.now().minusHours(12), LocalDateTime.now().plusHours(12));
        for (int i = 0; i < bunkerList.size(); i++) {
            bunkerList.get(i).setBunkerDate(lastDate.plusHours(i * 4));
        }
        bunkerList.forEach(bunkerOperation -> bunkerRepository.update(bunkerOperation.getBunkerDate().toLocalDate(), bunkerOperation.getBunkerOperationId()));
        return bunkerList.stream().limit(5).toList();
    }

    public List<ShipDto> getShips() {
        return shipRepository.findAll().stream().map(ShipDto::fromSource).toList();
    }
}
