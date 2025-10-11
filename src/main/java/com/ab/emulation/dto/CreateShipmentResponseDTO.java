package com.ab.emulation.dto;

public class CreateShipmentResponseDTO {
    private String shipmentId;
    private String referenceNumber;
    private String estimatedDeliveryTime;
    private String trackingUrl;
    private String label;

    public CreateShipmentResponseDTO() {
    }

    public CreateShipmentResponseDTO(String shipmentId, String referenceNumber, String estimatedDeliveryTime, 
                                   String trackingUrl, String label) {
        this.shipmentId = shipmentId;
        this.referenceNumber = referenceNumber;
        this.estimatedDeliveryTime = estimatedDeliveryTime;
        this.trackingUrl = trackingUrl;
        this.label = label;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getEstimatedDeliveryTime() {
        return estimatedDeliveryTime;
    }

    public void setEstimatedDeliveryTime(String estimatedDeliveryTime) {
        this.estimatedDeliveryTime = estimatedDeliveryTime;
    }

    public String getTrackingUrl() {
        return trackingUrl;
    }

    public void setTrackingUrl(String trackingUrl) {
        this.trackingUrl = trackingUrl;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    // Builder pattern without Lombok
    public static CreateShipmentResponseDTOBuilder builder() {
        return new CreateShipmentResponseDTOBuilder();
    }

    public static class CreateShipmentResponseDTOBuilder {
        private String shipmentId;
        private String referenceNumber;
        private String estimatedDeliveryTime;
        private String trackingUrl;
        private String label;

        public CreateShipmentResponseDTOBuilder shipmentId(String shipmentId) {
            this.shipmentId = shipmentId;
            return this;
        }

        public CreateShipmentResponseDTOBuilder referenceNumber(String referenceNumber) {
            this.referenceNumber = referenceNumber;
            return this;
        }

        public CreateShipmentResponseDTOBuilder estimatedDeliveryTime(String estimatedDeliveryTime) {
            this.estimatedDeliveryTime = estimatedDeliveryTime;
            return this;
        }

        public CreateShipmentResponseDTOBuilder trackingUrl(String trackingUrl) {
            this.trackingUrl = trackingUrl;
            return this;
        }

        public CreateShipmentResponseDTOBuilder label(String label) {
            this.label = label;
            return this;
        }

        public CreateShipmentResponseDTO build() {
            return new CreateShipmentResponseDTO(shipmentId, referenceNumber, estimatedDeliveryTime, trackingUrl, label);
        }
    }
}