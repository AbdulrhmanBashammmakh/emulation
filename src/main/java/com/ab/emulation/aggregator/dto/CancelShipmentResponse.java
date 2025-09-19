package com.ab.emulation.aggregator.dto;

public class CancelShipmentResponse {
    private String shipmentRef;
    private String status;
    private String carrierMessage;

    // Getters and setters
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
}
