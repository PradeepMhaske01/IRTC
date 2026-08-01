package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Bus;
import com.example.demo.exception.BusNotFoundExceptionn;
import com.example.demo.repo.BusRepo;

@Service
public class BusServiceImpl implements BusService {

    @Autowired
    private BusRepo busRepo;

    @Override
    public Bus saveBus(Bus bus) {
        return busRepo.save(bus);
    }

    @Override
    public List<Bus> searchBus(String source, String destination) {
        return busRepo.findBySourceAndDestination(source, destination);
    }

    @Override
    public List<Bus> getAllBus() {
        return busRepo.findAll();
    }

    @Override
    public Bus getBusById(Long id) {

        return busRepo.findById(id)
                .orElseThrow(() ->
                        new BusNotFoundExceptionn(
                                "Bus Not Found with Id : " + id,
                                HttpStatus.NOT_FOUND));
    }
}