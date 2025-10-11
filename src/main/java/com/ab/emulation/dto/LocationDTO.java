package com.ab.emulation.dto;

import java.math.BigDecimal;

public class LocationDTO {
    private Long id;
    private String name;
    private String phone;
    private String contactType;  // Could be enum in real implementation
    private String locationState;  // Could be enum in real implementation
    private String city;
    private String cityArea;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public LocationDTO() {
    }

    public LocationDTO(Long id, String name, String phone, String contactType, String locationState, 
                      String city, String cityArea, BigDecimal latitude, BigDecimal longitude) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.contactType = contactType;
        this.locationState = locationState;
        this.city = city;
        this.cityArea = cityArea;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getContactType() {
        return contactType;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public String getLocationState() {
        return locationState;
    }

    public void setLocationState(String locationState) {
        this.locationState = locationState;
    }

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

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    // Builder pattern without Lombok
    public static LocationDTOBuilder builder() {
        return new LocationDTOBuilder();
    }

    public static class LocationDTOBuilder {
        private Long id;
        private String name;
        private String phone;
        private String contactType;
        private String locationState;
        private String city;
        private String cityArea;
        private BigDecimal latitude;
        private BigDecimal longitude;

        public LocationDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public LocationDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public LocationDTOBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public LocationDTOBuilder contactType(String contactType) {
            this.contactType = contactType;
            return this;
        }

        public LocationDTOBuilder locationState(String locationState) {
            this.locationState = locationState;
            return this;
        }

        public LocationDTOBuilder city(String city) {
            this.city = city;
            return this;
        }

        public LocationDTOBuilder cityArea(String cityArea) {
            this.cityArea = cityArea;
            return this;
        }

        public LocationDTOBuilder latitude(BigDecimal latitude) {
            this.latitude = latitude;
            return this;
        }

        public LocationDTOBuilder longitude(BigDecimal longitude) {
            this.longitude = longitude;
            return this;
        }

        public LocationDTO build() {
            return new LocationDTO(id, name, phone, contactType, locationState, city, cityArea, latitude, longitude);
        }
    }
}