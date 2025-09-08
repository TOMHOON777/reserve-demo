package com.example.kafka.service;

import org.springframework.stereotype.Service;

import com.example.kafka.domain.Reservation;
import com.example.kafka.repository.ReservationRepository;

@Service
public class BookingService {
    private final ReservationRepository repository;

    public BookingService(ReservationRepository repository) {
        this.repository = repository;
    }

    public Reservation book(String guest, String room) {
        Reservation reservation = new Reservation(guest, room);
        reservation.confirm();
        return repository.save(reservation);
    }
}

