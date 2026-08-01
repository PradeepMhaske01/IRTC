package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Bus;

public interface BusRepo extends JpaRepository<Bus, Long> {

	
	 List<Bus> findBySourceAndDestination(String source, String destination);

}
