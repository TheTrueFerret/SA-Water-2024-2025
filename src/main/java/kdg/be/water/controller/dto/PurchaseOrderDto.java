package kdg.be.water.controller.dto;

import java.time.LocalDate;
import java.util.UUID;

public class PurchaseOrderDto {
    private UUID referenceUUID;
    private String poNumber;
    private LocalDate purchaseOrderDate;
    private boolean isFilled;

    public PurchaseOrderDto(UUID referenceUUID, String poNumber, LocalDate purchaseOrderDate, boolean isFilled) {
        this.referenceUUID = referenceUUID;
        this.poNumber = poNumber;
        this.purchaseOrderDate = purchaseOrderDate;
        this.isFilled = isFilled;
    }

    public UUID getreferenceUUID() {
        return referenceUUID;
    }

    public String getpoNumber() {
        return poNumber;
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
                "referenceUUID=" + referenceUUID +
                ", poNumber='" + poNumber + '\'' +
                ", purchaseOrderDate=" + purchaseOrderDate +
                ", isFilled=" + isFilled +
                '}';
    }
}
