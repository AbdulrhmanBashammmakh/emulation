package com.ab.emulation.datagen.dto;



public class CompanyDto {

    public CompanyDto() {
    }

    public CompanyDto(String name, String industry, String address, String phoneNumber, String email, int employeeCount) {
        this.name = name;
        this.industry = industry;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.employeeCount = employeeCount;
    }

    private String name;
    private String industry;
    private String address;
    private String phoneNumber;
    private String email;
    private int employeeCount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(int employeeCount) {
        this.employeeCount = employeeCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompanyDto that = (CompanyDto) o;
        if (employeeCount != that.employeeCount) return false;
        if (name != null ? !name.equals(that.name) : that.name != null) return false;
        if (industry != null ? !industry.equals(that.industry) : that.industry != null) return false;
        if (address != null ? !address.equals(that.address) : that.address != null) return false;
        if (phoneNumber != null ? !phoneNumber.equals(that.phoneNumber) : that.phoneNumber != null) return false;
        return email != null ? email.equals(that.email) : that.email == null;
    }

    @Override
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + (industry != null ? industry.hashCode() : 0);
        result = 31 * result + (address != null ? address.hashCode() : 0);
        result = 31 * result + (phoneNumber != null ? phoneNumber.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        result = 31 * result + employeeCount;
        return result;
    }
}