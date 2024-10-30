package kdg.be.water.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class BunkerOperation {
    @Id
    @GeneratedValue(generator = "UUID")
    private UUID bunkerOperationId;
    private LocalDateTime bunkerDate;
    private Boolean isCompleted;

    @OneToOne
    @JsonManagedReference
    private Ship ship;


    public BunkerOperation(Ship ship, LocalDateTime bunkerDate) {
        this.ship = ship;
        this.isCompleted = false;
    }

    public BunkerOperation() {
    }

    public UUID getBunkerOperationId() {
        return bunkerOperationId;
    }

    public LocalDateTime getBunkerDate() {
        return bunkerDate;
    }

    public void setBunkerDate(LocalDateTime bunkerDate) {
        this.bunkerDate = bunkerDate;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}
