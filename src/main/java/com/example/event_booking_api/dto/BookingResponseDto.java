package com.example.event_booking_api.dto;

import java.time.LocalDateTime;

// This class represents the booking data sent back to the frontend
public class BookingResponseDto {
    private Long bookingId;
    private String eventName;
    private String username;
    private int ticketsBooked;
    private LocalDateTime bookingTime;

    // Getters and Setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public int getTicketsBooked() { return ticketsBooked; }
    public void setTicketsBooked(int ticketsBooked) { this.ticketsBooked = ticketsBooked; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}