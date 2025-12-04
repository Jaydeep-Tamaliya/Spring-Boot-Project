package com.bookmyflight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Flight;
import com.bookmyflight.service.FlightService;

@RestController
@RequestMapping("/flight")
public class FlightController {

	@Autowired
	private FlightService flightService;
	
	//Add a single flight
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight)
	{
		return flightService.addFlight(flight);
	}
	
	//Fetch all flights
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights()
	{
		return flightService.getAllFlights();
	}
	
	//Fetch flight by flight id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id)
	{
		return flightService.getFlightById(id);
	}
	
	//Fetch flights by source and destination
	@GetMapping("/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(@PathVariable String source,@PathVariable String destination)
	{
		return flightService.getFlightsBySourceAndDestination(source, destination);
	}
	
	//Fetch flights by airline
	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(@PathVariable String airline)
	{
		return flightService.getFlightsByAirline(airline);
	}
	
	//Update a flight
	@PutMapping
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight)
	{
		return flightService.updateFlight(flight);
	}
	
	//Remove a flight by id
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable Integer id)
	{
		return flightService.deleteFlight(id);
	}
	
	//pagination & sorting
	@GetMapping("/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Flight>>> getAllFlightsByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String fieldName)
	{
		return flightService.getAllFlightsByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
}
