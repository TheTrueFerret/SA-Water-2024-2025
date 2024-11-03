package kdg.be.water.service;

import jakarta.transaction.Transactional;
import kdg.be.water.domain.BunkerOperation;
import kdg.be.water.repository.BunkerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class BunkerService {
    private final BunkerRepository bunkerRepository;
    private final Logger LOGGER = Logger.getLogger(BunkerService.class.getName());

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
        LOGGER.log(Level.INFO, "returned todays list of bunkers");
        return bunkerList.stream().limit(5).toList();
    }

    @Transactional
    public boolean completeBunkerOperation(String shipName) {
        BunkerOperation operation = bunkerRepository.findByShip_Name(shipName);
        if (operation != null) {
            operation.setCompleted(true);
            bunkerRepository.save(operation);
            LOGGER.log(Level.INFO, "updated a bunkerOperation to complete");
            return true;
        } else {
            LOGGER.log(Level.WARNING, "Cannot find ship with name " + shipName);
        }
        return false;
    }
}
