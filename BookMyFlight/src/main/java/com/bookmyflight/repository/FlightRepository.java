package com.bookmyflight.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyflight.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer>{

	//Get flight by source and destination
	public List<Flight> findBySourceAndDestination(String source,String destination);
	
	//Get flight by airline
	public List<Flight> findByAirline(String airline);
	
}
