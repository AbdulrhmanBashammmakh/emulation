package com.ab.emulation.aggregator.dto;

public class CancelShipmentRequest {
    private String shipmentRef;
    private String reason;

    // Getters and setters
    public String getShipmentRef() {
        return shipmentRef;
    }

    public void setShipmentRef(String shipmentRef) {
        this.shipmentRef = shipmentRef;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
