package com.bookmyflight.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyflight.dao.FlightDao;
import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Flight;

@Service
public class FlightService {
	
	@Autowired 
	private FlightDao flightDao;
	
	//Add a single flight
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight)
	{
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight added successfully");
		response.setData(flightDao.addFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.CREATED);
	}
	
	//Fetch all flights
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights()
	{
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All flight fetched successfully");
		response.setData(flightDao.getAllFlights());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	//Fetch flight by flight id
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id)
	{
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight with id "+id+" fetched successfully");
		response.setData(flightDao.getFlightById(id));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	//Fetch flights by source and destination
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(String source,String destination)
	{
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flights are fetched for source and destination");
		response.setData(flightDao.getFlightsBySourceAndDestination(source, destination));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	//Fetch flights by airline
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(String airline)
	{
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flights are fetched for airline :"+airline);
		response.setData(flightDao.getFlightsByAirline(airline));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	//Update a flight
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight)
	{
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight updated successfully");
		response.setData(flightDao.updateFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	//Remove a flight by id
	public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id)
	{
		ResponseStructure<String> response=new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight record with ID: "+id+" deleted");
		response.setData(flightDao.deleteFlight(id));
	
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
	}
	
	//pagination & sorting
	public ResponseEntity<ResponseStructure<Page<Flight>>> getAllFlightsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		ResponseStructure<Page<Flight>> response=new ResponseStructure<Page<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flights fetched for Page Number: "+(pageNumber+1)+" sorted by "+fieldName);
		response.setData(flightDao.getAllFlightsByPaginationAndSorting(pageNumber, pageSize, fieldName));
		
		return new ResponseEntity<ResponseStructure<Page<Flight>>>(response,HttpStatus.OK);
	}
	
}
