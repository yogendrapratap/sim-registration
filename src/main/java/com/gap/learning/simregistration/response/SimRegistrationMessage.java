package com.gap.learning.simregistration.response;

import java.time.LocalDate;

public class SimRegistrationMessage {

    private String applicationId;
    private String userName;
    private String email;
    private String aadharNo;
    private String address;
    private String status; // FAILED | ALLOCATED
    private String vendor;
    private String phonenumber;
    private String msisdn;
    private LocalDate createdDate;

    public String getApplicationId() {
        return applicationId;
    }

    public SimRegistrationMessage setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public SimRegistrationMessage setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public SimRegistrationMessage setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public SimRegistrationMessage setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public SimRegistrationMessage setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public SimRegistrationMessage setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getVendor() {
        return vendor;
    }

    public SimRegistrationMessage setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public SimRegistrationMessage setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
        return this;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public SimRegistrationMessage setMsisdn(String msisdn) {
        this.msisdn = msisdn;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public SimRegistrationMessage setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }
}
