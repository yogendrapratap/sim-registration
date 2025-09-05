package com.gap.learning.simregistration.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gap.learning.simregistration.request.SimRegistrationRequest;
import com.gap.learning.simregistration.response.SimRegistrationResponse;
import com.gap.learning.simregistration.service.SimRegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController("/simInfo")
public class SimRegistrationController {
    @Autowired
    private SimRegistrationService simRegistrationService;

    @PostMapping("/sim-registration")
    public ResponseEntity<String> registerSim(@Valid @RequestBody SimRegistrationRequest request) throws JsonProcessingException {
        String response = simRegistrationService.registerSim(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/fetch-sim-registration")
    public ResponseEntity<SimRegistrationResponse> fetchRegisterSim(@RequestParam String aadhaarNumber) {
        return ResponseEntity.ok(simRegistrationService.fetchRegisterSim(aadhaarNumber));
    }
}
