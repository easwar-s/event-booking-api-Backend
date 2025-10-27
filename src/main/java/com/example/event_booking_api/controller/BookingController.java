package com.example.event_booking_api.controller;

import com.example.event_booking_api.dto.BookingRequestDto;
import com.example.event_booking_api.dto.BookingResponseDto;
import com.example.event_booking_api.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Endpoint to create a new booking
    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(@RequestBody BookingRequestDto bookingRequest, Authentication authentication) {
        String username = authentication.getName();
        BookingResponseDto bookingResponse = bookingService.createBooking(bookingRequest, username);
        return ResponseEntity.ok(bookingResponse);
    }

    // Endpoint for a user to get their own bookings
    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingResponseDto>> getUserBookings(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(bookingService.findBookingsByUsername(username));
    }
}