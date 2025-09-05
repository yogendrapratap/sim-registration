package com.gap.learning.deliveryservice.listner;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gap.learning.deliveryservice.document.Delivery;
import com.gap.learning.deliveryservice.service.DeliveryService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DeliveryService deliveryService;

   @KafkaListener(topics = "${spring.kafka.topic}", groupId = "${consumer.group-id}")
   public void onMessage(ConsumerRecord<String, String> consumerRecord) throws JsonProcessingException {
        System.out.println("Received message partition: " + consumerRecord.partition());
        System.out.println("Received message value: " + consumerRecord.value());
        System.out.println("Received message key: " + consumerRecord.key());

       consumerRecord.headers().forEach(header -> System.out.println("Header Key: " + header.key() + " Header Value: " + header.value()));

       Delivery delivery = objectMapper.readValue(consumerRecord.value(), Delivery.class);

       deliveryService.saveDelivery(delivery);

    }
}
