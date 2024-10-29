package kdg.be.water.controller.dto;

import java.time.LocalDate;
import java.util.UUID;

public class PurchaseOrderDto {
    private UUID purchaseOrderId;
    private String purchaseOrderNumber;
    private LocalDate purchaseOrderDate;
    private boolean isFilled;

    public PurchaseOrderDto(UUID purchaseOrderId, String purchaseOrderNumber, LocalDate purchaseOrderDate, boolean isFilled) {
        this.purchaseOrderId = purchaseOrderId;
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.purchaseOrderDate = purchaseOrderDate;
        this.isFilled = isFilled;
    }

    public UUID getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public String getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public LocalDate getPurchaseOrderDate() {
        return purchaseOrderDate;
    }

    public boolean isFilled() {
        return isFilled;
    }

    @Override
    public String toString() {
        return "PurchaseOrderDto{" +
                "purchaseOrderId=" + purchaseOrderId +
                ", purchaseOrderNumber='" + purchaseOrderNumber + '\'' +
                ", purchaseOrderDate=" + purchaseOrderDate +
                ", isFilled=" + isFilled +
                '}';
    }
}
