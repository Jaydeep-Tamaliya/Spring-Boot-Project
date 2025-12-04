package com.bookmyflight.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyflight.dao.PassengerDao;
import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Passenger;

@Service
public class PassengerService {

	@Autowired
	private PassengerDao passengerDao;
	
	//Add one passenger
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger)
	{
		ResponseStructure<Passenger> response= new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Passengers saved successfully");
		response.setData(passengerDao.addPassenger(passenger));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.CREATED);
	}
	
	//Fetch all passengers
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger()
	{
		ResponseStructure<List<Passenger>> response= new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All passengers retrieved successfully");
		response.setData(passengerDao.getAllPassengers());
		
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	//Fetch passenger by passenger id
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id)
	{
		ResponseStructure<Passenger> response= new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passengers retrieved successfully for id "+id);
		response.setData(passengerDao.getPassengerById(id));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	//Fetch passenger by contact number
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerByContactNumber(Long contactNumber)
	{
		ResponseStructure<Passenger> response= new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger retrieved successfully for contactNumber "+contactNumber);
		response.setData(passengerDao.getPassengerByContactNumber(contactNumber));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	//Update passenger information
	public ResponseEntity<ResponseStructure<Passenger>> updatePassengerInfo(Passenger passenger)
	{
		ResponseStructure<Passenger> response= new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Info updated successfully");
		response.setData(passengerDao.updatePassengerInfo(passenger));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	//Fetch passengers by flight id
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengersByFlight(Integer id)
	{
		ResponseStructure<List<Passenger>> response= new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger details retrieved for id "+id);
		response.setData(passengerDao.getPassengersByFlight(id));
		
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	//pagination & sorting
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getAllPassengersByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		ResponseStructure<Page<Passenger>> response=new ResponseStructure<Page<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passengers fetched for Page Number: "+(pageNumber+1)+" sorted by "+fieldName);
		response.setData(passengerDao.getAllPassengersByPaginationAndSorting(pageNumber, pageSize, fieldName));
		
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response,HttpStatus.OK);
	}
	
 }
