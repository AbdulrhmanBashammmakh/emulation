package com.ab.emulation.dto;

public class GetShipmentInformationResponseDTO {
    private String shipmentId;
    private String referenceNumber;
    private String statusCode;
    private String statusDescription;
    private Double latitude;
    private Double longitude;
    private String timestamp;

    public GetShipmentInformationResponseDTO() {
    }

    public GetShipmentInformationResponseDTO(String shipmentId, String referenceNumber, String statusCode, 
                                           String statusDescription, Double latitude, Double longitude, String timestamp) {
        this.shipmentId = shipmentId;
        this.referenceNumber = referenceNumber;
        this.statusCode = statusCode;
        this.statusDescription = statusDescription;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    // Builder pattern without Lombok
    public static GetShipmentInformationResponseDTOBuilder builder() {
        return new GetShipmentInformationResponseDTOBuilder();
    }

    public static class GetShipmentInformationResponseDTOBuilder {
        private String shipmentId;
        private String referenceNumber;
        private String statusCode;
        private String statusDescription;
        private Double latitude;
        private Double longitude;
        private String timestamp;

        public GetShipmentInformationResponseDTOBuilder shipmentId(String shipmentId) {
            this.shipmentId = shipmentId;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder referenceNumber(String referenceNumber) {
            this.referenceNumber = referenceNumber;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder statusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder statusDescription(String statusDescription) {
            this.statusDescription = statusDescription;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder latitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder longitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        public GetShipmentInformationResponseDTOBuilder timestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public GetShipmentInformationResponseDTO build() {
            return new GetShipmentInformationResponseDTO(shipmentId, referenceNumber, statusCode, 
                                                       statusDescription, latitude, longitude, timestamp);
        }
    }
}