package com.officer.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.officer.dto.BookingHistoryResponse;
import com.officer.dto.BookingStatusUpdateRequest;
import com.officer.model.Booking;
import com.officer.service.BookingClient;



@RestController
@RequestMapping("/officer")
@CrossOrigin(origins = "http://localhost:4200")
public class OfficerController {
	
	@Autowired
	private BookingClient bookingClient;

    @PutMapping("/pickup/{bookingId}")
    public ResponseEntity<Booking> updatePickup(
            @PathVariable int bookingId,
            @RequestParam String pickupTime // in ISO format: "2025-08-23T10:15:30"
    ) {

        Booking booking = bookingClient.updatePickup(bookingId, pickupTime);
        return ResponseEntity.ok(booking);
    }
    
    @PutMapping("/drop/{bookingId}")
    public ResponseEntity<Booking> updateDrop(
            @PathVariable int bookingId,
            @RequestParam String dropTime 
    ) {

        Booking booking = bookingClient.updateDrop(bookingId, dropTime);
        return ResponseEntity.ok(booking);
    }
    
    @PutMapping("/bookings/{bookingId}/status")
    public ResponseEntity<?> updateBookingStatus(
            @PathVariable int bookingId,
            @RequestBody BookingStatusUpdateRequest request) {

        return bookingClient.updateBookingStatus(bookingId, request);
    }
    
    @GetMapping("/history/{userID}")
    public ResponseEntity<List<BookingHistoryResponse>> getBookingHistory(
            @PathVariable int userID) {
        List<BookingHistoryResponse> history = bookingClient.getBookingHistory(userID);
        if (history.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(history);
    }
    
	
    @GetMapping("/filter")
    public ResponseEntity<List<Booking>> getAllBookingsWithFilter(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate")   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate
    ) {
        return ResponseEntity.ok(bookingClient.getBookingHistoryWithFilter(startDate, endDate));
    }
	
    
    
    
}
