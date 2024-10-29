package kdg.be.water.repository;

import kdg.be.water.domain.Ship;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipRepository extends JpaRepository<Ship, UUID> {

    Ship findByName(String shipName);

    UUID getIDByName(String shipName);
}
