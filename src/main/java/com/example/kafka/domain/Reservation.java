package com.example.kafka.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    @Id @GeneratedValue
    private Long id;
    private String guest;
    private String room;
    private String status = "PENDING";

    public Reservation(String guest, String room) {
        this.guest = guest;
        this.room = room;
    }
    

    public void confirm() {
        this.status = "CONFIRMED";
    }
    // getters/setters
}

