package com.gap.learning.simregistration.request;

import jakarta.validation.constraints.*;

public class SimRegistrationRequest {

    @NotBlank(message = "User name is mandatory")
    @NotNull(message = "User name is mandatory")
    private String userName;

    @NotBlank(message = "Email is mandatory")
    @Email(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Email should be well formatted")
    private String email;

    @NotBlank(message = "Aadhar number is mandatory")
    @NotNull(message = "Aadhar number is mandatory")
    @Pattern(regexp = "^[0-9]{12}$", message = "Aadhar number should be 12 digits")
    private String aadharNo;

    @NotBlank(message = "Address is mandatory")
    @NotNull(message = "Address is mandatory")
    private String address;

    @NotBlank(message = "Vendor is mandatory")
    @NotNull(message = "Vendor is mandatory")
    private String vendor;

    public SimRegistrationRequest(String john, String mail, String number, String s, String vendorA) {
        this.userName = john;
        this.email = mail;
        this.aadharNo = number;
        this.address = s;
        this.vendor = vendorA;
    }

    public SimRegistrationRequest() {

    }

    public String getUserName() {
        return userName;
    }

    public SimRegistrationRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public SimRegistrationRequest setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public SimRegistrationRequest setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public SimRegistrationRequest setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getVendor() {
        return vendor;
    }

    public SimRegistrationRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
}
