package com.bookmyflight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Passenger;
import com.bookmyflight.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
	
	@Autowired
	private PassengerService passengerService;
	
	//Add one passenger
	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger)
	{
		return passengerService.addPassenger(passenger);
	}
	
	//Fetch all passengers
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger()
	{
		return passengerService.getAllPassenger();
	}
	
	//Fetch passenger by passenger id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id)
	{
		return passengerService.getPassengerById(id);
	}
	
	//Fetch passenger by contact number
	@GetMapping("/contact/{contactNumber}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerByContactNumber(@PathVariable Long contactNumber)
	{
		return passengerService.getPassengerByContactNumber(contactNumber);
	}
	
	//Update passenger information
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassengerInfo(@RequestBody Passenger passenger)
	{
		return passengerService.updatePassengerInfo(passenger);
	}
	
	//Fetch passengers by flight id
	@GetMapping("/flight/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengersByFlight(@PathVariable Integer id)
	{
		return passengerService.getPassengersByFlight(id);
	}
	
	//pagination & sorting
	@GetMapping("/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getAllPassengersByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String fieldName)
	{
		return passengerService.getAllPassengersByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
}
