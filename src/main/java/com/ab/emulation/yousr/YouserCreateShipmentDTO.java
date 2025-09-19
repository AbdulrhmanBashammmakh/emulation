package com.ab.emulation.yousr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class YouserCreateShipmentDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String aggregator;

    private String workflowId;

    private List<YousrShipmentDTO.PickupContact> pickupContact = new ArrayList<>();

    private YousrShipmentDTO.Contact dropoffContact;

    private YousrShipmentDTO.PackageHandlingInstructions packageHandlingInstructions;

    private boolean pharmacyDriverAssignmentFlag = false;

    private Integer cod = 0;

    private String orderReferenceNumberAccumulated;

    private YousrShipmentDTO.DeliveryType deliveryType;

    private OffsetDateTime createdAtDate = OffsetDateTime.now();
    
    public YouserCreateShipmentDTO() {
    }

    // Getters and setters
    public String getAggregator() {
        return aggregator;
    }

    public void setAggregator(String aggregator) {
        this.aggregator = aggregator;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(String workflowId) {
        this.workflowId = workflowId;
    }

    public List<YousrShipmentDTO.PickupContact> getPickupContact() {
        return pickupContact;
    }

    public void setPickupContact(List<YousrShipmentDTO.PickupContact> pickupContact) {
        this.pickupContact = pickupContact;
    }

    public YousrShipmentDTO.Contact getDropoffContact() {
        return dropoffContact;
    }

    public void setDropoffContact(YousrShipmentDTO.Contact dropoffContact) {
        this.dropoffContact = dropoffContact;
    }

    public YousrShipmentDTO.PackageHandlingInstructions getPackageHandlingInstructions() {
        return packageHandlingInstructions;
    }

    public void setPackageHandlingInstructions(YousrShipmentDTO.PackageHandlingInstructions packageHandlingInstructions) {
        this.packageHandlingInstructions = packageHandlingInstructions;
    }

    public boolean isPharmacyDriverAssignmentFlag() {
        return pharmacyDriverAssignmentFlag;
    }

    public void setPharmacyDriverAssignmentFlag(boolean pharmacyDriverAssignmentFlag) {
        this.pharmacyDriverAssignmentFlag = pharmacyDriverAssignmentFlag;
    }

    public Integer getCod() {
        return cod;
    }

    public void setCod(Integer cod) {
        this.cod = cod;
    }

    public String getOrderReferenceNumberAccumulated() {
        return orderReferenceNumberAccumulated;
    }

    public void setOrderReferenceNumberAccumulated(String orderReferenceNumberAccumulated) {
        this.orderReferenceNumberAccumulated = orderReferenceNumberAccumulated;
    }

    public YousrShipmentDTO.DeliveryType getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(YousrShipmentDTO.DeliveryType deliveryType) {
        this.deliveryType = deliveryType;
    }

    public OffsetDateTime getCreatedAtDate() {
        return createdAtDate;
    }

    public void setCreatedAtDate(OffsetDateTime createdAtDate) {
        this.createdAtDate = createdAtDate;
    }
}