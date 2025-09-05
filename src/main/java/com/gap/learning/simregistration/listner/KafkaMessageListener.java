package com.gap.learning.simregistration.listner;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gap.learning.simregistration.document.SimRegistration;
import com.gap.learning.simregistration.response.SimRegistrationMessage;
import com.gap.learning.simregistration.service.SimCardService;
import com.gap.learning.simregistration.service.SimRegistrationService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private SimCardService simCardService;

    @Autowired
    private SimRegistrationService simRegistrationService;

   @KafkaListener(topics = "${spring.kafka.topic}", groupId = "${consumer.group-id}")
   public void onMessage(ConsumerRecord<String, String> consumerRecord) throws JsonProcessingException {
        System.out.println("Received message partition: " + consumerRecord.partition());
        System.out.println("Received message value: " + consumerRecord.value());
        System.out.println("Received message key: " + consumerRecord.key());

       consumerRecord.headers().forEach(header -> System.out.println("Header Key: " + header.key() + " Header Value: " + header.value()));

       SimRegistrationMessage simRegistrationMessage = objectMapper.readValue(consumerRecord.value(), SimRegistrationMessage.class);

       SimRegistration simRegistration = new SimRegistration();
       BeanUtils.copyProperties(simRegistrationMessage, simRegistration);

       simRegistration.setStatus("ALLOCATED");
       simRegistrationService.save(simRegistration);

    }
}
