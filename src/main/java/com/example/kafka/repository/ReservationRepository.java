package com.example.kafka.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kafka.domain.Reservation;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {}

