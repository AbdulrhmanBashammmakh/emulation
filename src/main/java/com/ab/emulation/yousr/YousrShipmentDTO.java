package com.ab.emulation.yousr;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;

@JsonIgnoreProperties(ignoreUnknown = true)
public class YousrShipmentDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PickupContact implements Serializable {

        private static final long serialVersionUID = 1L;

        private ContactIdentity identity;
        private ContactLocation location;
        private Double pkgCost;
        private String orderReferenceNumber;
        private String currentAuthorizationId;
        
        public PickupContact() {
        }

        // Getters and setters
        public ContactIdentity getIdentity() {
            return identity;
        }

        public void setIdentity(ContactIdentity identity) {
            this.identity = identity;
        }

        public ContactLocation getLocation() {
            return location;
        }

        public void setLocation(ContactLocation location) {
            this.location = location;
        }

        public Double getPkgCost() {
            return pkgCost;
        }

        public void setPkgCost(Double pkgCost) {
            this.pkgCost = pkgCost;
        }

        public String getOrderReferenceNumber() {
            return orderReferenceNumber;
        }

        public void setOrderReferenceNumber(String orderReferenceNumber) {
            this.orderReferenceNumber = orderReferenceNumber;
        }

        public String getCurrentAuthorizationId() {
            return currentAuthorizationId;
        }

        public void setCurrentAuthorizationId(String currentAuthorizationId) {
            this.currentAuthorizationId = currentAuthorizationId;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Contact implements Serializable {

        private static final long serialVersionUID = 1L;

        private ContactIdentity identity;
        private ContactLocation location;
        private DeliveryTime deliveryTime;
        
        public Contact() {
        }

        // Getters and setters
        public ContactIdentity getIdentity() {
            return identity;
        }

        public void setIdentity(ContactIdentity identity) {
            this.identity = identity;
        }

        public ContactLocation getLocation() {
            return location;
        }

        public void setLocation(ContactLocation location) {
            this.location = location;
        }

        public DeliveryTime getDeliveryTime() {
            return deliveryTime;
        }

        public void setDeliveryTime(DeliveryTime deliveryTime) {
            this.deliveryTime = deliveryTime;
        }

        @JsonIgnore
        public boolean isDeliveryTimeScheduled() {
            if (deliveryTime == null || !deliveryTime.isDeliveryTimeScheduled()) {
                return false;
            }

            return true;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContactIdentity implements Serializable {

        private static final long serialVersionUID = 1L;

        private String id;
        private String name;
        private String phone;
        private ContactType contactType;
        
        public ContactIdentity() {
        }

        // Getters and setters
        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public ContactType getContactType() {
            return contactType;
        }

        public void setContactType(ContactType contactType) {
            this.contactType = contactType;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContactLocation implements Serializable {

        private static final long serialVersionUID = 1L;

        private String city;
        private String cityArea;
        private Coordinates coordinates;
        private DeliveryTime deliveryTime;
        
        public ContactLocation() {
        }

        // Getters and setters
        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCityArea() {
            return cityArea;
        }

        public void setCityArea(String cityArea) {
            this.cityArea = cityArea;
        }

        public Coordinates getCoordinates() {
            return coordinates;
        }

        public void setCoordinates(Coordinates coordinates) {
            this.coordinates = coordinates;
        }

        public DeliveryTime getDeliveryTime() {
            return deliveryTime;
        }

        public void setDeliveryTime(DeliveryTime deliveryTime) {
            this.deliveryTime = deliveryTime;
        }

        @JsonIgnore
        public boolean isDeliveryTimeScheduled() {
            if (deliveryTime == null || !deliveryTime.isDeliveryTimeScheduled()) {
                return false;
            }

            return true;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Coordinates implements Serializable {

        private static final long serialVersionUID = 1L;

        private Double latitude;
        private Double longitude;
        
        public Coordinates() {
        }

        // Getters and setters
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
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DeliveryTime implements Serializable {

        private static final long serialVersionUID = 1L;

        private Instant startTime;
        private Instant endTime;
        
        public DeliveryTime() {
        }

        // Getters and setters
        public Instant getStartTime() {
            return startTime;
        }

        public void setStartTime(Instant startTime) {
            this.startTime = startTime;
        }

        public Instant getEndTime() {
            return endTime;
        }

        public void setEndTime(Instant endTime) {
            this.endTime = endTime;
        }

        @JsonIgnore
        public boolean isDeliveryTimeScheduled() {
            if (startTime == null || endTime == null) {
                return false;
            }

            return true;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PackageHandlingInstructions implements Serializable {

        private static final long serialVersionUID = 1L;

        private int requiredDeliveryTimeInMinutes;
        private String temperature;
        
        public PackageHandlingInstructions() {
        }

        // Getters and setters
        public int getRequiredDeliveryTimeInMinutes() {
            return requiredDeliveryTimeInMinutes;
        }

        public void setRequiredDeliveryTimeInMinutes(int requiredDeliveryTimeInMinutes) {
            this.requiredDeliveryTimeInMinutes = requiredDeliveryTimeInMinutes;
        }

        public String getTemperature() {
            return temperature;
        }

        public void setTemperature(String temperature) {
            this.temperature = temperature;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class LocationHistoryRecord implements Serializable {

        private static final long serialVersionUID = 1L;

        private String awb;
        private Double latitude;
        private Double longitude;
        private String date;
        private String status;
        private String createdAt;
        
        public LocationHistoryRecord() {
        }

        // Getters and setters
        public String getAwb() {
            return awb;
        }

        public void setAwb(String awb) {
            this.awb = awb;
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

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }
    }

    public static enum DeliveryInitiatorType {
        ORDER,
        MEDICAL_DELIVERY_REQUEST,
    }

    public static enum DeliveryType {
        SD("Same Day Delivery"),
        ND("Next Day Delivery"),
        ED("Express Delivery");

        public final String description;

        private DeliveryType(String description) {
            this.description = description;
        }
    }

    public static enum ContactType {
        Pharmacy,
        Person,
    }
}