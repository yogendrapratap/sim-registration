package com.gap.learning.simregistration.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "sim_card")
public class SimCard {

    @Id
    private String id;

    private String phoneNumber;
    private String msisdn;
    private String vendor;
    private String status;


    public String getId() {
        return id;
    }

    public SimCard setId(String id) {
        this.id = id;
        return this;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public SimCard setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public SimCard setMsisdn(String msisdn) {
        this.msisdn = msisdn;
        return this;
    }

    public String getVendor() {
        return vendor;
    }

    public SimCard setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public SimCard setStatus(String status) {
        this.status = status;
        return this;
    }
}
