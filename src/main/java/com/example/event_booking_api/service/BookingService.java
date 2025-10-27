package com.example.event_booking_api.service;

import com.example.event_booking_api.dto.BookingRequestDto;
import com.example.event_booking_api.dto.BookingResponseDto;
import com.example.event_booking_api.model.Booking;
import com.example.event_booking_api.model.Event;
import com.example.event_booking_api.model.User;
import com.example.event_booking_api.repository.BookingRepository;
import com.example.event_booking_api.repository.EventRepository;
import com.example.event_booking_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto bookingRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepository.findById(bookingRequest.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (event.getAvailableTickets() < bookingRequest.getTicketsBooked()) {
            throw new RuntimeException("Not enough tickets available");
        }

        // Update available tickets
        event.setAvailableTickets(event.getAvailableTickets() - bookingRequest.getTicketsBooked());
        eventRepository.save(event);

        // Create and save the booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setEvent(event);
        booking.setTicketsBooked(bookingRequest.getTicketsBooked());
        booking.setBookingTime(LocalDateTime.now());
        Booking savedBooking = bookingRepository.save(booking);

        return convertToDto(savedBooking);
    }

    public List<BookingResponseDto> findBookingsByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getBookings().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    // Helper method to convert a Booking entity to a DTO
    private BookingResponseDto convertToDto(Booking booking) {
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(booking.getId());
        dto.setEventName(booking.getEvent().getName());
        dto.setUsername(booking.getUser().getUsername());
        dto.setTicketsBooked(booking.getTicketsBooked());
        dto.setBookingTime(booking.getBookingTime());
        return dto;
    }
}