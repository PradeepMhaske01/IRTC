package com.example.demo.service;

import com.example.demo.entity.Booking;
import com.example.demo.request.BookingRequest;

public interface BookingService {
	public Booking bookBus(BookingRequest request);

}
