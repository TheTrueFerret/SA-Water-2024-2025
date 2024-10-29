package kdg.be.water.controller.dto;

import kdg.be.water.domain.Ship;

import java.time.LocalDateTime;

public class ShipDto {
    private String name;
    private int orderNumber;
    private final LocalDateTime arrivalTime;

    public ShipDto(String name, int orderNumber) {
        this.name = name;
        this.orderNumber = orderNumber;
        this.arrivalTime = LocalDateTime.now();
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Ship toSource() {
        return new Ship(name, arrivalTime);
    }

    public static ShipDto fromSource(Ship ship) {
        return new ShipDto(ship.getName(), ship.getOrderNumber() != null ? ship.getOrderNumber() : 0);
    }
}