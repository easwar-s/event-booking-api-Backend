package com.example.event_booking_api.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_booking_api.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {}