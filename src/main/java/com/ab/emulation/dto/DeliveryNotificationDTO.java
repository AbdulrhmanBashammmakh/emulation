package com.ab.emulation.dto;

import java.time.Instant;

public class DeliveryNotificationDTO {
    private String shipmentId;
    private String orderReference;
    private String status;
    private String message;
    private Instant timestamp;
    private String deliveryPerson;
    private String location;

    public DeliveryNotificationDTO() {
    }

    public DeliveryNotificationDTO(String shipmentId, String orderReference, String status, String message, 
                                 Instant timestamp, String deliveryPerson, String location) {
        this.shipmentId = shipmentId;
        this.orderReference = orderReference;
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
        this.deliveryPerson = deliveryPerson;
        this.location = location;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getOrderReference() {
        return orderReference;
    }

    public void setOrderReference(String orderReference) {
        this.orderReference = orderReference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getDeliveryPerson() {
        return deliveryPerson;
    }

    public void setDeliveryPerson(String deliveryPerson) {
        this.deliveryPerson = deliveryPerson;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Builder pattern without Lombok
    public static DeliveryNotificationDTOBuilder builder() {
        return new DeliveryNotificationDTOBuilder();
    }

    public static class DeliveryNotificationDTOBuilder {
        private String shipmentId;
        private String orderReference;
        private String status;
        private String message;
        private Instant timestamp;
        private String deliveryPerson;
        private String location;

        public DeliveryNotificationDTOBuilder shipmentId(String shipmentId) {
            this.shipmentId = shipmentId;
            return this;
        }

        public DeliveryNotificationDTOBuilder orderReference(String orderReference) {
            this.orderReference = orderReference;
            return this;
        }

        public DeliveryNotificationDTOBuilder status(String status) {
            this.status = status;
            return this;
        }

        public DeliveryNotificationDTOBuilder message(String message) {
            this.message = message;
            return this;
        }

        public DeliveryNotificationDTOBuilder timestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public DeliveryNotificationDTOBuilder deliveryPerson(String deliveryPerson) {
            this.deliveryPerson = deliveryPerson;
            return this;
        }

        public DeliveryNotificationDTOBuilder location(String location) {
            this.location = location;
            return this;
        }

        public DeliveryNotificationDTO build() {
            return new DeliveryNotificationDTO(shipmentId, orderReference, status, message, timestamp, deliveryPerson, location);
        }
    }
}