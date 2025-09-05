package com.gap.learning.simregistration.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${spring.kafka.topic}")
    private String kafkaTopic;

    @Bean
    public NewTopic getNewTopic() {
        return TopicBuilder
                .name(kafkaTopic)
                .replicas(1)
                .partitions(1)
                .build();
    }
}
