package com.gap.learning.simregistration.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "sim_registration")
public class SimRegistration {

    public SimRegistration() {

    }

    public SimRegistration(String applicationId, String userName, String email, String aadharNo, String address, String status, String vendor, String phonenumber, String msisdn, LocalDate createdDate) {
        this.applicationId = applicationId;
        this.userName = userName;
        this.email = email;
        this.aadharNo = aadharNo;
        this.address = address;
        this.status = status;
        this.vendor = vendor;
        this.phonenumber = phonenumber;
        this.msisdn = msisdn;
        this.createdDate = createdDate;
    }

    @Id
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

    public SimRegistration setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public SimRegistration setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public SimRegistration setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public SimRegistration setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public SimRegistration setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public SimRegistration setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getVendor() {
        return vendor;
    }

    public SimRegistration setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public SimRegistration setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
        return this;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public SimRegistration setMsisdn(String msisdn) {
        this.msisdn = msisdn;
        return this;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public SimRegistration setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
        return this;
    }
}
