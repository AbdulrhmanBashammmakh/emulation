package com.ab.emulation.datagen.dto;

import java.util.Objects;



public class ShipmentRequest {

    public ShipmentRequest() {
    }

    public ShipmentRequest(String shipmentRef, String carrier, String serviceLevel, Address sender, Address recipient, PackageInfo packageInfo, String labelFormat) {
        this.shipmentRef = shipmentRef;
        this.carrier = carrier;
        this.serviceLevel = serviceLevel;
        this.sender = sender;
        this.recipient = recipient;
        this.packageInfo = packageInfo;
        this.labelFormat = labelFormat;
    }

    private String shipmentRef;
    private String carrier;
    private String serviceLevel;
    private Address sender;
    private Address recipient;
    private PackageInfo packageInfo;
    private String labelFormat;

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

    public Address getSender() {
        return sender;
    }

    public void setSender(Address sender) {
        this.sender = sender;
    }

    public Address getRecipient() {
        return recipient;
    }

    public void setRecipient(Address recipient) {
        this.recipient = recipient;
    }

    public PackageInfo getPackageInfo() {
        return packageInfo;
    }

    public void setPackageInfo(PackageInfo packageInfo) {
        this.packageInfo = packageInfo;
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
        ShipmentRequest that = (ShipmentRequest) o;
        return Objects.equals(shipmentRef, that.shipmentRef) &&
               Objects.equals(carrier, that.carrier) &&
               Objects.equals(serviceLevel, that.serviceLevel) &&
               Objects.equals(sender, that.sender) &&
               Objects.equals(recipient, that.recipient) &&
               Objects.equals(packageInfo, that.packageInfo) &&
               Objects.equals(labelFormat, that.labelFormat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shipmentRef, carrier, serviceLevel, sender, recipient, packageInfo, labelFormat);
    }

    public static class Address {

        public Address() {
        }

        public Address(String name, String company, String address1, String address2, String city, String state, String postalCode, String country, String phone, String email) {
            this.name = name;
            this.company = company;
            this.address1 = address1;
            this.address2 = address2;
            this.city = city;
            this.state = state;
            this.postalCode = postalCode;
            this.country = country;
            this.phone = phone;
            this.email = email;
        }

        private String name;
        private String company;
        private String address1;
        private String address2;
        private String city;
        private String state;
        private String postalCode;
        private String country;
        private String phone;
        private String email;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }

        public String getAddress1() {
            return address1;
        }

        public void setAddress1(String address1) {
            this.address1 = address1;
        }

        public String getAddress2() {
            return address2;
        }

        public void setAddress2(String address2) {
            this.address2 = address2;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Address address = (Address) o;
            return Objects.equals(name, address.name) &&
                   Objects.equals(company, address.company) &&
                   Objects.equals(address1, address.address1) &&
                   Objects.equals(address2, address.address2) &&
                   Objects.equals(city, address.city) &&
                   Objects.equals(state, address.state) &&
                   Objects.equals(postalCode, address.postalCode) &&
                   Objects.equals(country, address.country) &&
                   Objects.equals(phone, address.phone) &&
                   Objects.equals(email, address.email);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, company, address1, address2, city, state, postalCode, country, phone, email);
        }

        @Override
        public String toString() {
            return "Address{" +
                   "name='" + name + '\'' +
                   ", company='" + company + '\'' +
                   ", address1='" + address1 + '\'' +
                   ", address2='" + address2 + '\'' +
                   ", city='" + city + '\'' +
                   ", state='" + state + '\'' +
                   ", postalCode='" + postalCode + '\'' +
                   ", country='" + country + '\'' +
                   ", phone='" + phone + '\'' +
                   ", email='" + email + '\'' +
                   '}';
        }
    }
    
    public static class PackageInfo {

        public PackageInfo() {
        }

        public PackageInfo(Double weight, String weightUnit, Double length, Double width, Double height, String dimensionUnit, String description) {
            this.weight = weight;
            this.weightUnit = weightUnit;
            this.length = length;
            this.width = width;
            this.height = height;
            this.dimensionUnit = dimensionUnit;
            this.description = description;
        }

        private Double weight;
        private String weightUnit;
        private Double length;
        private Double width;
        private Double height;
        private String dimensionUnit;
        private String description;

        public Double getWeight() {
            return weight;
        }

        public void setWeight(Double weight) {
            this.weight = weight;
        }

        public String getWeightUnit() {
            return weightUnit;
        }

        public void setWeightUnit(String weightUnit) {
            this.weightUnit = weightUnit;
        }

        public Double getLength() {
            return length;
        }

        public void setLength(Double length) {
            this.length = length;
        }

        public Double getWidth() {
            return width;
        }

        public void setWidth(Double width) {
            this.width = width;
        }

        public Double getHeight() {
            return height;
        }

        public void setHeight(Double height) {
            this.height = height;
        }

        public String getDimensionUnit() {
            return dimensionUnit;
        }

        public void setDimensionUnit(String dimensionUnit) {
            this.dimensionUnit = dimensionUnit;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            PackageInfo that = (PackageInfo) o;
            return Objects.equals(weight, that.weight) &&
                   Objects.equals(weightUnit, that.weightUnit) &&
                   Objects.equals(length, that.length) &&
                   Objects.equals(width, that.width) &&
                   Objects.equals(height, that.height) &&
                   Objects.equals(dimensionUnit, that.dimensionUnit) &&
                   Objects.equals(description, that.description);
        }

        @Override
        public int hashCode() {
            return Objects.hash(weight, weightUnit, length, width, height, dimensionUnit, description);
        }

        @Override
        public String toString() {
            return "PackageInfo{" +
                   "weight=" + weight +
                   ", weightUnit='" + weightUnit + '\'' +
                   ", length=" + length +
                   ", width=" + width +
                   ", height=" + height +
                   ", dimensionUnit='" + dimensionUnit + '\'' +
                   ", description='" + description + '\'' +
                   '}';
        }
    }
}
