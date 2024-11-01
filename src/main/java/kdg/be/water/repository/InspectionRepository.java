package kdg.be.water.repository;

import kdg.be.water.domain.InspectionOperation;
import kdg.be.water.domain.Ship;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InspectionRepository extends JpaRepository<InspectionOperation, UUID> {
    InspectionOperation findByShip_ShipId(java.util.UUID shipId);

    List<InspectionOperation> findAllByIsCompletedFalse();

    List<InspectionOperation> findAllByIsCompletedTrue();
}
