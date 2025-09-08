package com.example.kafka.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ReservationConsumer {
    @KafkaListener(topics = "reservations", groupId = "hotel-service")
    public void listen(String message) {
        System.out.println("📩 Received from Kafka: " + message);
    }
}

