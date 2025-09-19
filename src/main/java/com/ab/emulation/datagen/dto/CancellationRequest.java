package com.ab.emulation.datagen.dto;



public class CancellationRequest {

    public CancellationRequest() {
    }

    public CancellationRequest(String shipmentRef, String reason) {
        this.shipmentRef = shipmentRef;
        this.reason = reason;
    }

    private String shipmentRef;
    private String reason;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CancellationRequest that = (CancellationRequest) o;
        if (shipmentRef != null ? !shipmentRef.equals(that.shipmentRef) : that.shipmentRef != null) return false;
        return reason != null ? reason.equals(that.reason) : that.reason == null;
    }

    @Override
    public int hashCode() {
        int result = shipmentRef != null ? shipmentRef.hashCode() : 0;
        result = 31 * result + (reason != null ? reason.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "CancellationRequest{" +
                "shipmentRef='" + shipmentRef + "\'" +
                ", reason='" + reason + "\'" +
                "}";
    }
}