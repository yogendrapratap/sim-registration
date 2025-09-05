package com.gap.learning.simregistration.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gap.learning.simregistration.response.SimRegistrationMessage;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaProducerServiceTest {
    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;
    @Mock
    private ObjectMapper objectMapper;
    @InjectMocks
    private KafkaProducerService kafkaProducerService;

    @BeforeEach
    void setUp() {
        // Set topic via reflection since @Value won't work in unit test
        try {
            java.lang.reflect.Field field = KafkaProducerService.class.getDeclaredField("kafkaTopic");
            field.setAccessible(true);
            field.set(kafkaProducerService, "test-topic");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DisplayName("Should send message successfully and complete future")
    @Test
    void sendResultAsyncReturnsCompletedFutureOnSuccess() throws Exception {
        SimRegistrationMessage message = new SimRegistrationMessage();
        message.setApplicationId("appId");
        when(objectMapper.writeValueAsString(message)).thenReturn("json-message");
        SendResult<String, String> sendResult = mock(SendResult.class);
        CompletableFuture<SendResult<String, String>> future = CompletableFuture.completedFuture(sendResult);
        when(kafkaTemplate.send(any(ProducerRecord.class))).thenReturn(future);
        CompletableFuture<SendResult<String, String>> result = kafkaProducerService.sendResultAsync(message);
        assertTrue(result.isDone());
    }

    @DisplayName("Should handle exception and complete exceptionally when Kafka send fails")
    @Test
    void sendResultAsyncCompletesExceptionallyOnKafkaError() throws Exception {
        SimRegistrationMessage message = new SimRegistrationMessage();
        message.setApplicationId("appId");
        when(objectMapper.writeValueAsString(message)).thenReturn("json-message");
        CompletableFuture<SendResult<String, String>> future = new CompletableFuture<>();
        future.completeExceptionally(new RuntimeException("Kafka error"));
        when(kafkaTemplate.send(any(ProducerRecord.class))).thenReturn(future);
        CompletableFuture<SendResult<String, String>> result = kafkaProducerService.sendResultAsync(message);
        assertTrue(result.isCompletedExceptionally());
    }

    @DisplayName("Should throw JsonProcessingException when serialization fails")
    @Test
    void sendResultAsyncThrowsJsonProcessingExceptionOnSerializationError() throws Exception {
        SimRegistrationMessage message = new SimRegistrationMessage();
        message.setApplicationId("appId");
        when(objectMapper.writeValueAsString(message)).thenThrow(new JsonProcessingException("Serialization error") {});
        assertThrows(JsonProcessingException.class, () -> kafkaProducerService.sendResultAsync(message));
    }
}

