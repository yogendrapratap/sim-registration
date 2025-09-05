package com.gap.learning.simregistration.response;

public class SimCardResponse {

    private String id;

    private String phoneNumber;
    private String msisdn;
    private String vendor;
    private String status;

    public String getId() {
        return id;
    }

    public SimCardResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public SimCardResponse setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public SimCardResponse setMsisdn(String msisdn) {
        this.msisdn = msisdn;
        return this;
    }

    public String getVendor() {
        return vendor;
    }

    public SimCardResponse setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public SimCardResponse setStatus(String status) {
        this.status = status;
        return this;
    }
}
