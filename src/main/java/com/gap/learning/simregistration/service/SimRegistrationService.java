package com.gap.learning.simregistration.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gap.learning.simregistration.document.SimRegistration;
import com.gap.learning.simregistration.exception.RegistrationException;
import com.gap.learning.simregistration.repository.SimRegistrationRepository;
import com.gap.learning.simregistration.request.SimRegistrationRequest;
import com.gap.learning.simregistration.response.SimCardResponse;
import com.gap.learning.simregistration.response.SimRegistrationMessage;
import com.gap.learning.simregistration.response.SimRegistrationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class SimRegistrationService {

    @Autowired
    private SimCardService simCardService;

    @Autowired
    private SimRegistrationRepository simRegistrationRepository;


    Logger logger = LoggerFactory.getLogger(SimRegistrationService.class);

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public String registerSim(SimRegistrationRequest request) throws JsonProcessingException {

        SimRegistrationMessage simRegistrationMessage = new SimRegistrationMessage();
        BeanUtils.copyProperties(request, simRegistrationMessage);

        simRegistrationMessage.setApplicationId(UUID.randomUUID().toString());
        simRegistrationMessage.setCreatedDate(LocalDate.now());

        SimCardResponse simCardResponse = simCardService.findSimCard(request.getVendor(), "OPEN");
        if(simCardResponse == null) {
            throw new RegistrationException("No SIM card available for the selected vendor");
        }
        simCardService.updateSimCardStatus(simCardResponse.getId(), "ALLOCATION_IN_PROGRESS");
        simRegistrationMessage.setStatus("ALLOCATION_IN_PROGRESS");
        simRegistrationMessage.setMsisdn(simCardResponse.getMsisdn());
        simRegistrationMessage.setPhonenumber(simCardResponse.getPhoneNumber());


        CompletableFuture<SendResult<String, String>> completableFuture = kafkaProducerService.sendResultAsync(simRegistrationMessage);

        boolean messageStatus = waitForKafkaResult(completableFuture);

        if(messageStatus) {
            simCardService.updateSimCardStatus(simCardResponse.getId(), "IN_USE");
        }

        System.out.println(messageStatus ? "Message Sent Successfully" : "Message Send Failed...");



        return messageStatus ? "Message Sent Successfully" : "Message Send Failed...";
    }


    private boolean waitForKafkaResult(CompletableFuture<SendResult<String, String>> future) {
        try {
            future.get();
            return true;
        } catch (Exception e) {
            logger.error("Kafka send failed: {}", e.getMessage(), e);
            return false;
        }
    }

    public void save(SimRegistration simRegistration) {

        simRegistrationRepository.save(simRegistration);
    }

    public SimRegistrationResponse fetchRegisterSim(String aadhaarNumber) {

        if(aadhaarNumber == null || aadhaarNumber.isEmpty()) {
            throw new RegistrationException("Aadhaar number is mandatory to get the registration details");
        }
        SimRegistration simRegistration = simRegistrationRepository.findByAadharNo(aadhaarNumber);

        if(simRegistration == null) {
            throw new RegistrationException("No Sim Registration exist for the Aadhaar number");
        }
        SimRegistrationResponse simRegistrationResponse = new SimRegistrationResponse();
        BeanUtils.copyProperties(simRegistration, simRegistrationResponse);

        return simRegistrationResponse;

    }
}
