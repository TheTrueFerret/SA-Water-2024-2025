package kdg.be.water.repository;

import kdg.be.water.domain.Ship;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository
public interface ShipRepository extends JpaRepository<Ship, UUID> {

    Ship findByName(String shipName);

    UUID getIDByName(String shipName);

    @Query("SELECT s FROM Ship s WHERE s.name = :shipName AND s.arrivalTime BETWEEN :minTime AND :maxTime")
    Ship findByNameAndTime(String shipName, LocalDateTime minTime, LocalDateTime maxTime);
}
