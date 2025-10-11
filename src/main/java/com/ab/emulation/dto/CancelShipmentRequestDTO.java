package com.ab.emulation.dto;

public class CancelShipmentRequestDTO {
    private String shipmentRef;
    private String cancellationType;
    private String reason;

    public CancelShipmentRequestDTO() {
    }

    public CancelShipmentRequestDTO(String shipmentRef, String cancellationType, String reason) {
        this.shipmentRef = shipmentRef;
        this.cancellationType = cancellationType;
        this.reason = reason;
    }

    public String getShipmentRef() {
        return shipmentRef;
    }

    public void setShipmentRef(String shipmentRef) {
        this.shipmentRef = shipmentRef;
    }

    public String getCancellationType() {
        return cancellationType;
    }

    public void setCancellationType(String cancellationType) {
        this.cancellationType = cancellationType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    // Builder pattern without Lombok
    public static CancelShipmentRequestDTOBuilder builder() {
        return new CancelShipmentRequestDTOBuilder();
    }

    public static class CancelShipmentRequestDTOBuilder {
        private String shipmentRef;
        private String cancellationType;
        private String reason;

        public CancelShipmentRequestDTOBuilder shipmentRef(String shipmentRef) {
            this.shipmentRef = shipmentRef;
            return this;
        }

        public CancelShipmentRequestDTOBuilder cancellationType(String cancellationType) {
            this.cancellationType = cancellationType;
            return this;
        }

        public CancelShipmentRequestDTOBuilder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public CancelShipmentRequestDTO build() {
            return new CancelShipmentRequestDTO(shipmentRef, cancellationType, reason);
        }
    }
}