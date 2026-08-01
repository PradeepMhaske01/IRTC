package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Booking;
import com.example.demo.entity.Bus;
import com.example.demo.repo.BookingRepo;
import com.example.demo.repo.BusRepo;
import com.example.demo.request.BookingRequest;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private BusRepo busRepo;

    @Override
    public Booking bookBus(BookingRequest request) {

        Bus bus = busRepo.findById(request.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus Not Found"));

        if (bus.getAvailableSeats() < request.getSeatCount()) {
            throw new RuntimeException("Seats Not Available");
        }

        bus.setAvailableSeats(bus.getAvailableSeats() - request.getSeatCount());

        busRepo.save(bus);

        Booking booking = new Booking();
        booking.setPassengerName(request.getPassengerName());
        booking.setSeatCount(request.getSeatCount());
        booking.setJourneyDate(request.getJourneyDate());
        booking.setBus(bus);

        return bookingRepo.save(booking);
    }
}