package kdg.be.water.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Ship {
    @Id
    @GeneratedValue(generator = "UUID")
    private UUID shipId;
    private String name;
    private UUID orderId;
    private Integer orderNumber;
    private boolean isOrderCompleted = false;
    private LocalDateTime arrivalTime;

    @OneToOne(mappedBy = "ship")
    private BunkerOperation bunkerOperation;

    @OneToOne(mappedBy = "ship")
    private InspectionOperation inspectionOperation;

    public Ship(String name,LocalDateTime arrivalTime) {
        this.name = name;
        this.arrivalTime = arrivalTime;
    }

    public Ship() {
    }

    public UUID getShipId() {
        return shipId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID setOrderId(UUID orderId) {
        return orderId;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public BunkerOperation getBunkerOperation() {
        return bunkerOperation;
    }

    public Integer getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Integer orderNumber) {
        this.orderNumber = orderNumber;
    }

    public InspectionOperation getInspectionOperation() {
        return inspectionOperation;
    }

    public void setInspectionOperation(InspectionOperation inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    public boolean isOrderCompleted() {
        return isOrderCompleted;
    }

    public void setOrderCompleted(boolean orderCompleted) {
        isOrderCompleted = orderCompleted;
    }
}
