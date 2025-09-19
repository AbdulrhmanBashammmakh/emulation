package com.ab.emulation.datagen.dto;



public class LabelResponse {

    public LabelResponse() {
    }

    public LabelResponse(String shipmentRef, String labelUrl, String labelFormat) {
        this.shipmentRef = shipmentRef;
        this.labelUrl = labelUrl;
        this.labelFormat = labelFormat;
    }

    private String shipmentRef;
    private String labelUrl;
    private String labelFormat;

    public String getShipmentRef() {
        return shipmentRef;
    }

    public void setShipmentRef(String shipmentRef) {
        this.shipmentRef = shipmentRef;
    }

    public String getLabelUrl() {
        return labelUrl;
    }

    public void setLabelUrl(String labelUrl) {
        this.labelUrl = labelUrl;
    }

    public String getLabelFormat() {
        return labelFormat;
    }

    public void setLabelFormat(String labelFormat) {
        this.labelFormat = labelFormat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LabelResponse that = (LabelResponse) o;
        if (shipmentRef != null ? !shipmentRef.equals(that.shipmentRef) : that.shipmentRef != null) return false;
        if (labelUrl != null ? !labelUrl.equals(that.labelUrl) : that.labelUrl != null) return false;
        return labelFormat != null ? labelFormat.equals(that.labelFormat) : that.labelFormat == null;
    }

    @Override
    public int hashCode() {
        int result = shipmentRef != null ? shipmentRef.hashCode() : 0;
        result = 31 * result + (labelUrl != null ? labelUrl.hashCode() : 0);
        result = 31 * result + (labelFormat != null ? labelFormat.hashCode() : 0);
        return result;
    }
}
