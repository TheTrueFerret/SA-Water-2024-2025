package kdg.be.water.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class InspectionOperation {
    @Id
    @GeneratedValue(generator = "UUID")
    private UUID inspectionOperationId;
    private LocalDateTime inspectionDate;
    private Boolean isCompleted = false;
    @OneToOne
    @JsonManagedReference
    private Ship ship;

    public InspectionOperation(Ship ship) {
        this.inspectionOperationId = inspectionOperationId;
        this.ship = ship;
    }

    public InspectionOperation() {
    }

    public UUID getInspectionOperationId() {
        return inspectionOperationId;
    }

    public LocalDateTime getInspectionDate() {
        return inspectionDate;
    }

    public Ship getShip() {
        return ship;
    }

    public Boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public void setInspectionOperationId(UUID inspectionOperationId) {
        this.inspectionOperationId = inspectionOperationId;
    }

    public void setInspectionDate(LocalDateTime inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }
}
