package com.example.kafka.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ReservationProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public ReservationProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendReservationEvent(String message) {
        kafkaTemplate.send("reservations", message);
    }
}
