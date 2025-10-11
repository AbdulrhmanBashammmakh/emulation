package com.ab.emulation.dto;

import java.util.List;

public class CreateShipmentRequestDTO {
    private String shipmentId;
    private String serviceType;
    private String temperatureRequired;
    private Double totalWeight;
    private String weightUnit;

    private List<LocationDTO> pickup;
    private LocationDTO dropoff;
    private PaymentDTO payment;

    public CreateShipmentRequestDTO() {
    }

    // Constructor with all fields
    public CreateShipmentRequestDTO(String shipmentId, String serviceType, String temperatureRequired, 
                                  Double totalWeight, String weightUnit, List<LocationDTO> pickup, 
                                  LocationDTO dropoff, PaymentDTO payment) {
        this.shipmentId = shipmentId;
        this.serviceType = serviceType;
        this.temperatureRequired = temperatureRequired;
        this.totalWeight = totalWeight;
        this.weightUnit = weightUnit;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.payment = payment;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTemperatureRequired() {
        return temperatureRequired;
    }

    public void setTemperatureRequired(String temperatureRequired) {
        this.temperatureRequired = temperatureRequired;
    }

    public Double getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(Double totalWeight) {
        this.totalWeight = totalWeight;
    }

    public String getWeightUnit() {
        return weightUnit;
    }

    public void setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
    }

    public List<LocationDTO> getPickup() {
        return pickup;
    }

    public void setPickup(List<LocationDTO> pickup) {
        this.pickup = pickup;
    }

    public LocationDTO getDropoff() {
        return dropoff;
    }

    public void setDropoff(LocationDTO dropoff) {
        this.dropoff = dropoff;
    }

    public PaymentDTO getPayment() {
        return payment;
    }

    public void setPayment(PaymentDTO payment) {
        this.payment = payment;
    }

    // Builder pattern without Lombok
    public static CreateShipmentRequestDTOBuilder builder() {
        return new CreateShipmentRequestDTOBuilder();
    }

    public static class CreateShipmentRequestDTOBuilder {
        private String shipmentId;
        private String serviceType;
        private String temperatureRequired;
        private Double totalWeight;
        private String weightUnit;
        private List<LocationDTO> pickup;
        private LocationDTO dropoff;
        private PaymentDTO payment;

        public CreateShipmentRequestDTOBuilder shipmentId(String shipmentId) {
            this.shipmentId = shipmentId;
            return this;
        }

        public CreateShipmentRequestDTOBuilder serviceType(String serviceType) {
            this.serviceType = serviceType;
            return this;
        }

        public CreateShipmentRequestDTOBuilder temperatureRequired(String temperatureRequired) {
            this.temperatureRequired = temperatureRequired;
            return this;
        }

        public CreateShipmentRequestDTOBuilder totalWeight(Double totalWeight) {
            this.totalWeight = totalWeight;
            return this;
        }

        public CreateShipmentRequestDTOBuilder weightUnit(String weightUnit) {
            this.weightUnit = weightUnit;
            return this;
        }

        public CreateShipmentRequestDTOBuilder pickup(List<LocationDTO> pickup) {
            this.pickup = pickup;
            return this;
        }

        public CreateShipmentRequestDTOBuilder dropoff(LocationDTO dropoff) {
            this.dropoff = dropoff;
            return this;
        }

        public CreateShipmentRequestDTOBuilder payment(PaymentDTO payment) {
            this.payment = payment;
            return this;
        }

        public CreateShipmentRequestDTO build() {
            return new CreateShipmentRequestDTO(shipmentId, serviceType, temperatureRequired, 
                                              totalWeight, weightUnit, pickup, dropoff, payment);
        }
    }
}