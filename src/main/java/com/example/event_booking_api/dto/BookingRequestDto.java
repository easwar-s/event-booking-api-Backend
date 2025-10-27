package com.example.event_booking_api.dto;

//This class represents the data sent from the frontend to create a booking
public class BookingRequestDto {
 private Long eventId;
 private int ticketsBooked;

 // Getters and Setters
 public Long getEventId() { return eventId; }
 public void setEventId(Long eventId) { this.eventId = eventId; }
 public int getTicketsBooked() { return ticketsBooked; }
 public void setTicketsBooked(int ticketsBooked) { this.ticketsBooked = ticketsBooked; }
}