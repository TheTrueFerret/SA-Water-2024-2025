package kdg.be.water.repository;

import kdg.be.water.domain.BunkerOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BunkerRepository extends JpaRepository<BunkerOperation, UUID> {

    @Query("""
            SELECT b FROM BunkerOperation b
            JOIN b.ship s WHERE s.arrivalTime
            BETWEEN :startTime AND :endTime
            """)
    List<BunkerOperation> findForToday(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Query("""
            SELECT MAX(b.bunkerDate)
            FROM BunkerOperation b
            """)
    LocalDateTime getLastBunkerDate();

    @Modifying
    @Query("""
            UPDATE BunkerOperation b SET b.bunkerDate = :bunkerDate
            WHERE b.bunkerOperationId = :bunkerId
            """)
    void update(@Param("bunkerDate") LocalDateTime bunkerDate, @Param("bunkerId") UUID bunkerId);

    Optional<BunkerOperation> findByShip_ShipId(UUID shipId);

    Optional<BunkerOperation> findByShip_Name(String shipName);
}
