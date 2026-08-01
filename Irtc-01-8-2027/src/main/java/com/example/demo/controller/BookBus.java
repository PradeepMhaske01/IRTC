package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Booking;
import com.example.demo.request.BookingRequest;
import com.example.demo.service.BookingServiceImpl;

@RestController
public class BookBus {
	
	@Autowired
	BookingServiceImpl bookingServiceImpl;
	@PostMapping("/booking")
	public Booking book(
	@RequestBody BookingRequest request){

	return bookingServiceImpl.bookBus(request);

	}

}
