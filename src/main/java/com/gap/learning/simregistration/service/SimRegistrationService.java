package com.gap.learning.simregistration.response;

import com.gap.learning.simregistration.request.SimRegistrationRequest;
import com.gap.learning.simregistration.SimRegistrationResponse;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
public class SimRegistrationService {
    public SimRegistrationResponse registerSim(SimRegistrationRequest request) {
        // Basic validation
        if (request.getUserName() == null || request.getUserName().isEmpty()) {
            throw new IllegalArgumentException("Invalid user name");
        }
        if (request.getEmail() == null || !request.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (request.getAadharNo() == null || !request.getAadharNo().matches("^[0-9]{12}$")) {
            throw new IllegalArgumentException("Invalid Aadhar number");
        }
        if (request.getVendor() == null || request.getVendor().isEmpty()) {
            throw new IllegalArgumentException("Invalid vendor name");
        }
        // Simulate registration
        SimRegistrationResponse response = new SimRegistrationResponse();
        response.setApplicationId(UUID.randomUUID().toString());
        response.setUserName(request.getUserName());
        response.setEmail(request.getEmail());
        response.setAadharNo(request.getAadharNo());
        response.setAddress(request.getAddress());
        response.setVendor(request.getVendor());
        response.setStatus("ALLOCATED");
        response.setPhonenumber("9999999999"); // Simulated
        response.setMsisdn("919999999999"); // Simulated
        response.setCreatedDate(Instant.now());
        return response;
    }
}
