package kdg.be.water.repository;

import kdg.be.water.domain.InspectionOperation;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InspectionRepository extends JpaRepository<InspectionOperation, UUID> {
    Optional<InspectionOperation> findByShip_ShipId(java.util.UUID shipId);

    List<InspectionOperation> findAllByIsCompletedFalse();

    List<InspectionOperation> findAllByIsCompletedTrue();
}
