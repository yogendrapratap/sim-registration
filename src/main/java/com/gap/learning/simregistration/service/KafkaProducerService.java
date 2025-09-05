package com.gap.learning.simregistration.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gap.learning.simregistration.response.SimRegistrationMessage;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.Header;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducerService {

    Logger logger = org.slf4j.LoggerFactory.getLogger(KafkaProducerService.class);

    @Value("${spring.kafka.topic}")
    private String kafkaTopic;

    ObjectMapper objectMapper;

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.kafkaTemplate = kafkaTemplate;
    }

    public CompletableFuture<SendResult<String, String>> sendResultAsync(SimRegistrationMessage message) throws JsonProcessingException {
        String key = message.getApplicationId();
        String value  = objectMapper.writeValueAsString(message);

        Header headers = new RecordHeader("sim-topic", "sim-topic".getBytes());
        List<Header> headerList = List.of(headers);

        ProducerRecord<String, String> producerRecord = new ProducerRecord<>(kafkaTopic, null, key, value, headerList);

        CompletableFuture<SendResult<String, String>>  future = kafkaTemplate.send(producerRecord);

        return future.whenComplete((record, throwable) -> {
            if (throwable != null) {
                logger.debug("Message delivery unsuccessful  = {}", record);
            } else {
                logger.debug("Successful record = {}", record.getProducerRecord().key());
                logger.debug("Message sent to partition = {}", record.getProducerRecord().partition());
            }
        });
    }

}
