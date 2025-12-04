package com.bookmyflight.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.bookmyflight.entity.Flight;
import com.bookmyflight.exception.NoRecordAvailableException;
import com.bookmyflight.exception.IdNotFoundException;
import com.bookmyflight.repository.FlightRepository;

@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	//Add a single flight
	public Flight addFlight(Flight flight)
	{
		return flightRepository.save(flight);
	}
	
	//Fetch all flights
	public List<Flight> getAllFlights()
	{
		List<Flight> lf=flightRepository.findAll();
		if(lf.isEmpty())
			throw new NoRecordAvailableException("No Flights are available");
		else
			return lf;
	}
	
	//Fetch flight by flight id
	public Flight getFlightById(Integer id)
	{
		Optional<Flight> opt=flightRepository.findById(id);
		if(opt.isPresent())
			return opt.get();
		else
			throw new NoRecordAvailableException("No flight available since id is invalid");
	}
	
	//Fetch flights by source and destination
	public List<Flight> getFlightsBySourceAndDestination(String source,String destination)
	{
		List<Flight> lf=flightRepository.findBySourceAndDestination(source, destination);
		if(lf.isEmpty())
			throw new NoRecordAvailableException("No Flights are available on selected route");
		else 
			return lf;
	}
	
	//Fetch flights by airline
	public List<Flight> getFlightsByAirline(String airline)
	{
		List<Flight> lf=flightRepository.findByAirline(airline);
		if(lf.isEmpty())
			throw new NoRecordAvailableException("No Flights are available on selected airline");
		else
			return lf;
	}
	
	//Update a flight
	public Flight updateFlight(Flight flight)
	{
		if(flight.getId()==null)
			throw new IdNotFoundException("Id must be passed to update a flight");
		
		Optional<Flight> opt=flightRepository.findById(flight.getId());
		if(opt.isPresent())
			return flightRepository.save(flight);
		else
			throw new IdNotFoundException("Entered Id not existing in DB, Enter valid Id");
		
	}
	
	//Remove a flight by id
	public String deleteFlight(Integer id)
	{
		Optional<Flight> opt=flightRepository.findById(id);
		if(opt.isPresent())
		{
			flightRepository.delete(opt.get());
			return "Success";
		}
		else
			throw new IdNotFoundException("Flight record with ID: "+id+" does not exist in the DB");
	}
	
	//pagination & sorting
	public Page<Flight> getAllFlightsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		Page<Flight> flights=flightRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName)));
		if(flights.isEmpty())
			throw new NoRecordAvailableException("No flight available");
		
		return flights;
	}
}
