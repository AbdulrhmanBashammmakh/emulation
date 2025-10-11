package com.ab.emulation.dto;

public class CancelShipmentResponseDTO {
    private String shipmentRef;
    private String status;
    private String carrierMessage;

    public CancelShipmentResponseDTO() {
    }

    public CancelShipmentResponseDTO(String shipmentRef, String status, String carrierMessage) {
        this.shipmentRef = shipmentRef;
        this.status = status;
        this.carrierMessage = carrierMessage;
    }

    public String getShipmentRef() {
        return shipmentRef;
    }

    public void setShipmentRef(String shipmentRef) {
        this.shipmentRef = shipmentRef;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCarrierMessage() {
        return carrierMessage;
    }

    public void setCarrierMessage(String carrierMessage) {
        this.carrierMessage = carrierMessage;
    }

    // Builder pattern without Lombok
    public static CancelShipmentResponseDTOBuilder builder() {
        return new CancelShipmentResponseDTOBuilder();
    }

    public static class CancelShipmentResponseDTOBuilder {
        private String shipmentRef;
        private String status;
        private String carrierMessage;

        public CancelShipmentResponseDTOBuilder shipmentRef(String shipmentRef) {
            this.shipmentRef = shipmentRef;
            return this;
        }

        public CancelShipmentResponseDTOBuilder status(String status) {
            this.status = status;
            return this;
        }

        public CancelShipmentResponseDTOBuilder carrierMessage(String carrierMessage) {
            this.carrierMessage = carrierMessage;
            return this;
        }

        public CancelShipmentResponseDTO build() {
            return new CancelShipmentResponseDTO(shipmentRef, status, carrierMessage);
        }
    }
}