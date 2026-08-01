package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Bus;
import com.example.demo.service.BusService;

@RestController
public class BusController {

    @Autowired
    private BusService busService;

    @PostMapping("/bus")
    public Bus saveBus(@RequestBody Bus bus) {
        return busService.saveBus(bus);
    }

    @GetMapping("/buses")
    public List<Bus> search(
            @RequestParam String source,
            @RequestParam String destination) {

        return busService.searchBus(source, destination);
    }

    @GetMapping("/bus")
    public List<Bus> getAllBus() {
        return busService.getAllBus();
    }

    @GetMapping("/bus/{id}")
    public Bus getBus(@PathVariable Long id) {
        return busService.getBusById(id);
    }
}