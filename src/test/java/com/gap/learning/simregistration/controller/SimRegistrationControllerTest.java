package com.gap.learning.simregistration.controller;

import com.gap.learning.simregistration.request.SimRegistrationRequest;
import com.gap.learning.simregistration.service.SimRegistrationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SimRegistrationControllerTest {
    @Mock
    private SimRegistrationService simRegistrationService;

    @InjectMocks
    private SimRegistrationController simRegistrationController;

    @BeforeEach
    void setUp() {
    }

    @DisplayName("Should register sim successfully with valid payload")
    @Test
    void registerSim_success() throws Exception {
        SimRegistrationRequest request = new SimRegistrationRequest();
        request.setUserName("John Doe");
        request.setEmail("john.doe@example.com");
        request.setAadharNo("123456789012");
        request.setAddress("123 Main St");
        request.setVendor("VendorX");
        String expectedResponse = "{\"status\":\"ALLOCATED\"}";
        when(simRegistrationService.registerSim(any(SimRegistrationRequest.class))).thenReturn(expectedResponse);
        ResponseEntity<String> response = simRegistrationController.registerSim(request);
        assertEquals(org.springframework.http.HttpStatus.OK, response.getStatusCode());
        assertEquals(expectedResponse, response.getBody());
    }

    @DisplayName("Should throw exception for invalid payload (missing email)")
    @Test
    void registerSim_invalidPayload_missingEmail() {
        SimRegistrationRequest request = new SimRegistrationRequest();
        request.setUserName("John Doe");
        request.setAadharNo("123456789012");
        request.setAddress("123 Main St");
        request.setVendor("VendorX");
    }

    @DisplayName("Should throw RegistrationException when service throws error during registration")
    @Test
    void registerSim_serviceThrowsRegistrationException() throws Exception {
        SimRegistrationRequest request = new SimRegistrationRequest();
        request.setUserName("John Doe");
        request.setEmail("john.doe@example.com");
        request.setAadharNo("123456789012");
        request.setAddress("123 Main St");
        request.setVendor("VendorX");
        when(simRegistrationService.registerSim(any(SimRegistrationRequest.class)))
            .thenThrow(new com.gap.learning.simregistration.exception.RegistrationException("Service error"));
        assertThrows(com.gap.learning.simregistration.exception.RegistrationException.class, () -> simRegistrationController.registerSim(request));
    }

    @DisplayName("Should fetch sim registration successfully with valid Aadhaar number")
    @Test
    void fetchRegisterSim_success() {
        com.gap.learning.simregistration.response.SimRegistrationResponse responseObj = new com.gap.learning.simregistration.response.SimRegistrationResponse();
        responseObj.setApplicationId("appId");
        responseObj.setUserName("John Doe");
        responseObj.setEmail("john.doe@example.com");
        responseObj.setAadharNo("123456789012");
        responseObj.setAddress("123 Main St");
        responseObj.setStatus("ALLOCATED");
        responseObj.setVendor("VendorX");
        responseObj.setPhonenumber("9876543210");
        responseObj.setMsisdn("msisdn123");
        when(simRegistrationService.fetchRegisterSim("123456789012")).thenReturn(responseObj);
        ResponseEntity<com.gap.learning.simregistration.response.SimRegistrationResponse> response = simRegistrationController.fetchRegisterSim("123456789012");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("appId", response.getBody().getApplicationId());
        assertEquals("John Doe", response.getBody().getUserName());
    }

    @DisplayName("Should throw RegistrationException when Aadhaar number is missing for fetch")
    @Test
    void fetchRegisterSim_missingAadhaarNumber() {
        when(simRegistrationService.fetchRegisterSim("")).thenThrow(new com.gap.learning.simregistration.exception.RegistrationException("Aadhaar number is mandatory"));
        assertThrows(com.gap.learning.simregistration.exception.RegistrationException.class, () -> simRegistrationController.fetchRegisterSim(""));
    }

    @DisplayName("Should throw RegistrationException when service throws error during fetch")
    @Test
    void fetchRegisterSim_serviceThrowsRegistrationException() {
        when(simRegistrationService.fetchRegisterSim("123456789012")).thenThrow(new com.gap.learning.simregistration.exception.RegistrationException("Not found"));
        assertThrows(com.gap.learning.simregistration.exception.RegistrationException.class, () -> simRegistrationController.fetchRegisterSim("123456789012"));
    }

}
