package com.invoice.service;

import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.invoice.model.Booking;



@FeignClient(url ="http://localhost:8082" ,name = "BookingService")
public interface BookingClient {
	
	 @GetMapping("/booking/{bookingID}")
	 public Optional<Booking> getBooking(@PathVariable("bookingID") int id);

}
