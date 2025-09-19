package com.ab.emulation.datagen.dto;



public class PersonDto {

    public PersonDto() {
    }

    public PersonDto(String firstName, String lastName, String email, String phoneNumber, int age, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.address = address;
    }

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private int age;
    private String address;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PersonDto personDto = (PersonDto) o;
        if (age != personDto.age) return false;
        if (firstName != null ? !firstName.equals(personDto.firstName) : personDto.firstName != null) return false;
        if (lastName != null ? !lastName.equals(personDto.lastName) : personDto.lastName != null) return false;
        if (email != null ? !email.equals(personDto.email) : personDto.email != null) return false;
        if (phoneNumber != null ? !phoneNumber.equals(personDto.phoneNumber) : personDto.phoneNumber != null) return false;
        return address != null ? address.equals(personDto.address) : personDto.address == null;
    }

    @Override
    public int hashCode() {
        int result = firstName != null ? firstName.hashCode() : 0;
        result = 31 * result + (lastName != null ? lastName.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        result = 31 * result + (phoneNumber != null ? phoneNumber.hashCode() : 0);
        result = 31 * result + age;
        result = 31 * result + (address != null ? address.hashCode() : 0);
        return result;
    }}
