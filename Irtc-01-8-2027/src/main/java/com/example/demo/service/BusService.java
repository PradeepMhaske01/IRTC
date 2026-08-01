package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Bus;

public interface BusService {

    Bus saveBus(Bus bus);

    List<Bus> searchBus(String source, String destination);

    List<Bus> getAllBus();

    Bus getBusById(Long id);
}