package com.bookmyflight.dao;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.bookmyflight.entity.Booking;
import com.bookmyflight.entity.Flight;
import com.bookmyflight.entity.Passenger;
import com.bookmyflight.exception.IdNotFoundException;
import com.bookmyflight.exception.NoRecordAvailableException;
import com.bookmyflight.repository.FlightRepository;
import com.bookmyflight.repository.PassengerRepository;

@Repository
public class PassengerDao {
	
	@Autowired
	private FlightRepository flightRepository;

	@Autowired
	private PassengerRepository passengerRepository;
	
	//Add one passenger
	public Passenger addPassenger(Passenger passenger)
	{
		return passengerRepository.save(passenger);
	}
	
	//Fetch all passengers
	public List<Passenger> getAllPassengers()
	{
		List<Passenger> passengers=passengerRepository.findAll();
		if(passengers.isEmpty())
			throw new NoRecordAvailableException("No Passenger info found");
		
		return passengers;
	}
	
	//Fetch passenger by passenger id
	public Passenger getPassengerById(Integer id)
	{
		Optional<Passenger> opt=passengerRepository.findById(id);
		if(opt.isPresent())
			return opt.get();
		
		throw new NoRecordAvailableException("No passenger found with id "+id);
	}
	
	//Fetch passenger by contact number 
	public Passenger getPassengerByContactNumber(Long contactNumber)
	{
		Optional<Passenger> passenger=passengerRepository.findByContactNumber(contactNumber);
		if(passenger.isEmpty())
			throw new NoRecordAvailableException("No passenger found with entered contactNumber");
		
		return passenger.get();
	}
	
	//Update passenger information
	public Passenger updatePassengerInfo(Passenger passenger)
	{
		if(passenger.getId()==null)
			throw new IdNotFoundException("Id must required to update Passenger Info");
		
		Optional<Passenger> opt=passengerRepository.findById(passenger.getId());
		Passenger updatePassenger=opt.get();
		if(opt.isPresent())
		{
			updatePassenger.setAge(passenger.getAge());
			updatePassenger.setName(passenger.getName());
			updatePassenger.setContactNumber(passenger.getContactNumber());
			updatePassenger.setGender(passenger.getGender());
			updatePassenger.setSeatNumber(passenger.getSeatNumber());
			
			return passengerRepository.save(updatePassenger);
		}
		
		throw new IdNotFoundException("Enter valid Passenger id to update passenger info");
	}
	
	//Fetch passengers by flight id
	public List<Passenger> getPassengersByFlight(Integer id)
	{
		Optional<Flight> opt=flightRepository.findById(id);
		if(opt.isEmpty())
			throw new IdNotFoundException("Unable to get passengers by passed flight id");
		
		Flight flight=opt.get();
		List<Booking> bookings=flight.getBookings();
		if(bookings.isEmpty())
			throw new NoRecordAvailableException("Passengers not found for flight with id "+id+" Since Booking not done yet by anyone");
		
		List<Passenger> passengers=new ArrayList<Passenger>();
		
		if(bookings!=null && !bookings.isEmpty())
		{
			
			for (Booking booking : bookings) {
				if(booking.getPassengers()!=null)
					passengers.addAll(booking.getPassengers());
			}
		}
		
		return passengers;
	}
	
	//pagination & sorting
	public Page<Passenger> getAllPassengersByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		Page<Passenger> passengers=passengerRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName)));
		if(passengers.isEmpty())
			throw new NoRecordAvailableException("No Passenger available");
				
			return passengers;
	}
	
}
