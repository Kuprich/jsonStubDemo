package com.example.rest_stub_service.service;

import com.example.rest_stub_service.model.Person;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Person> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Person> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, Person person) {
        kafkaTemplate.send(topic, person);
    }
}
