package kdg.be.water.controller.dto;

public class HandelingenDto {
    private String shipName;
    private boolean isBunkering;
    private boolean isInspection;
    private boolean isLoaded;
    private String message = "";

    public HandelingenDto(String shipName, boolean isBunkering, boolean isInspection, boolean isLoaded, String message) {
        this.shipName = shipName;
        this.isBunkering = isBunkering;
        this.isInspection = isInspection;
        this.isLoaded = isLoaded;
        this.message = message;
    }

    public HandelingenDto() {

    }

    public HandelingenDto(String errorMessage, String shipName) {
        this.shipName = shipName;
        this.message = errorMessage;
    }

    public String getShipName() {
        return shipName;
    }

    public boolean isBunkering() {
        return isBunkering;
    }

    public void setBunkering(boolean bunkering) {
        isBunkering = bunkering;
    }

    public boolean isInspection() {
        return isInspection;
    }

    public void setInspection(boolean inspection) {
        isInspection = inspection;
    }

    public boolean isLoaded() {
        return isLoaded;
    }

    public void setLoaded(boolean loaded) {
        isLoaded = loaded;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String errorMessage) {
        this.message = errorMessage;
    }
}
