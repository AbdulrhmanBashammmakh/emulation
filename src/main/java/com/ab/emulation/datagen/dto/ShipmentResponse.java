package com.ab.emulation.datagen.dto;


import java.time.LocalDateTime;
import java.util.Objects;

public class ShipmentResponse {

    public ShipmentResponse() {
    }

    public ShipmentResponse(String shipmentRef, String carrier, String serviceLevel, String status, LocalDateTime createdDate, LocalDateTime estimatedDeliveryDate, TrackingInfo trackingInfo, String labelUrl) {
        this.shipmentRef = shipmentRef;
        this.carrier = carrier;
        this.serviceLevel = serviceLevel;
        this.status = status;
        this.createdDate = createdDate;
        this.estimatedDeliveryDate = estimatedDeliveryDate;
        this.trackingInfo = trackingInfo;
        this.labelUrl = labelUrl;
    }

    private String shipmentRef;
    private String carrier;
    private String serviceLevel;
    private String status;
    private LocalDateTime createdDate;
    private LocalDateTime estimatedDeliveryDate;
    private TrackingInfo trackingInfo;
    private String labelUrl;

    public String getShipmentRef() {
        return shipmentRef;
    }

    public void setShipmentRef(String shipmentRef) {
        this.shipmentRef = shipmentRef;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getServiceLevel() {
        return serviceLevel;
    }

    public void setServiceLevel(String serviceLevel) {
        this.serviceLevel = serviceLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getEstimatedDeliveryDate() {
        return estimatedDeliveryDate;
    }

    public void setEstimatedDeliveryDate(LocalDateTime estimatedDeliveryDate) {
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }

    public TrackingInfo getTrackingInfo() {
        return trackingInfo;
    }

    public void setTrackingInfo(TrackingInfo trackingInfo) {
        this.trackingInfo = trackingInfo;
    }

    public String getLabelUrl() {
        return labelUrl;
    }

    public void setLabelUrl(String labelUrl) {
        this.labelUrl = labelUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShipmentResponse that = (ShipmentResponse) o;
        return Objects.equals(shipmentRef, that.shipmentRef) &&
               Objects.equals(carrier, that.carrier) &&
               Objects.equals(serviceLevel, that.serviceLevel) &&
               Objects.equals(status, that.status) &&
               Objects.equals(createdDate, that.createdDate) &&
               Objects.equals(estimatedDeliveryDate, that.estimatedDeliveryDate) &&
               Objects.equals(trackingInfo, that.trackingInfo) &&
               Objects.equals(labelUrl, that.labelUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shipmentRef, carrier, serviceLevel, status, createdDate, estimatedDeliveryDate, trackingInfo, labelUrl);
    }

    public static class TrackingInfo {

        public TrackingInfo() {
        }

        public TrackingInfo(String trackingNumber, String trackingUrl) {
            this.trackingNumber = trackingNumber;
            this.trackingUrl = trackingUrl;
        }

        private String trackingNumber;
        private String trackingUrl;

        public String getTrackingNumber() {
            return trackingNumber;
        }

        public void setTrackingNumber(String trackingNumber) {
            this.trackingNumber = trackingNumber;
        }

        public String getTrackingUrl() {
            return trackingUrl;
        }

        public void setTrackingUrl(String trackingUrl) {
            this.trackingUrl = trackingUrl;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TrackingInfo that = (TrackingInfo) o;
            return Objects.equals(trackingNumber, that.trackingNumber) &&
                   Objects.equals(trackingUrl, that.trackingUrl);
        }

        @Override
        public int hashCode() {
            return Objects.hash(trackingNumber, trackingUrl);
        }

        @Override
        public String toString() {
            return "TrackingInfo{" +
                   "trackingNumber='" + trackingNumber + '\'' +
                   ", trackingUrl='" + trackingUrl + '\'' +
                   '}';
        }
    }
}