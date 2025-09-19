package com.ab.emulation.aggregator.dto;

import java.util.List;

public class CreateShipmentRequest {
    private String shipmentId;
    private String serviceType;
    private String temperatureRequired;
    private double totalWeight;
    private List<PickupLocation> pickup;
    private DropoffLocation dropoff;
    private Payment payment;
    private String useCase;

    // Getters and setters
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

    public double getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(double totalWeight) {
        this.totalWeight = totalWeight;
    }

    public List<PickupLocation> getPickup() {
        return pickup;
    }

    public void setPickup(List<PickupLocation> pickup) {
        this.pickup = pickup;
    }

    public DropoffLocation getDropoff() {
        return dropoff;
    }

    public void setDropoff(DropoffLocation dropoff) {
        this.dropoff = dropoff;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public String getUseCase() {
        return useCase;
    }

    public void setUseCase(String useCase) {
        this.useCase = useCase;
    }
}
