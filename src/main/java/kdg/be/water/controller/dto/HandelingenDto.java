package kdg.be.water.controller.dto;

public class HandelingenDto {
    private boolean isBunkering;
    private boolean isInspection;
    private boolean isLoaded;

    public HandelingenDto(boolean isBunkering, boolean isInspection, boolean isLoaded) {
        this.isBunkering = isBunkering;
        this.isInspection = isInspection;
        this.isLoaded = isLoaded;
    }

    public HandelingenDto(){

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
}
