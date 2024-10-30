package kdg.be.water.service;

import jakarta.transaction.Transactional;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.repository.BunkerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BunkerService {
    private final BunkerRepository bunkerRepository;

    public BunkerService(BunkerRepository bunkerRepository) {
        this.bunkerRepository = bunkerRepository;
    }

    @Transactional
    public List<BunkerOperation> getTodaysBunkerList() {
        LocalDateTime lastDate = bunkerRepository.getLastBunkerDate() != null ? bunkerRepository.getLastBunkerDate() : LocalDateTime.now();
        LocalDateTime startDate = (lastDate != null && lastDate.plusHours(4).isAfter(LocalDateTime.now()))
                ? LocalDateTime.now().plusMinutes(30) : lastDate;

        List<BunkerOperation> bunkerList = bunkerRepository.findForToday(LocalDateTime.now().minusHours(12), LocalDateTime.now().plusHours(12));
        for (int i = 0; i < bunkerList.size(); i++) {
            bunkerList.get(i).setBunkerDate(startDate.plusHours(i * 4));
        }
        bunkerList.forEach(bunkerOperation -> bunkerRepository.update(bunkerOperation.getBunkerDate(), bunkerOperation.getBunkerOperationId()));
        return bunkerList.stream().limit(5).toList();
    }


    public boolean completeBunkerOperation(String shipName) {
        BunkerOperation operation = bunkerRepository.findByShip_Name(shipName);
        if (operation != null) {
            operation.setCompleted(true);
            bunkerRepository.save(operation);
            return true;
        }
        return false;
    }
}
