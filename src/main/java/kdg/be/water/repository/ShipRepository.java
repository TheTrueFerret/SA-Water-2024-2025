package kdg.be.water.repository;

import kdg.be.water.domain.Ship;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ShipRepository extends JpaRepository<Ship, UUID> {

    Optional<Ship> findByName(String shipName);

    @Query("""
            SELECT s FROM Ship s
            WHERE s.name = :shipName
            AND s.arrivalTime BETWEEN :minTime AND :maxTime
            """)
    Optional<Ship> findByNameAndTime(String shipName, LocalDateTime minTime, LocalDateTime maxTime);
}
