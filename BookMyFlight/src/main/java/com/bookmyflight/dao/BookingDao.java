package com.bookmyflight.dao;
import java.time.LocalDate;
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
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.BookingStatus;
import com.bookmyflight.exception.NoRecordAvailableException;
import com.bookmyflight.exception.IdNotFoundException;
import com.bookmyflight.repository.BookingRepository;
import com.bookmyflight.repository.FlightRepository;

@Repository
public class BookingDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	@Autowired
	private BookingRepository bookingRepository;
	
	//Create a one booking
	public Booking createBooking(Booking booking)
	{
		if(booking.getFlight()==null||booking.getFlight().getId()==null)
		{
			throw new IdNotFoundException("Id must be provided to create a booking");
		}
		
		Optional<Flight> opt=flightRepository.findById(booking.getFlight().getId());
		if(opt.isEmpty())
		{
			throw new IdNotFoundException("Flight with id "+booking.getFlight().getId()+" does not exist , Enter valid id");
		}
		else
		{
			booking.setFlight(opt.get());
		}
		
		if(booking.getPassengers()!=null && !booking.getPassengers().isEmpty())
		{
			for (Passenger  passenger : booking.getPassengers())
			{
				passenger.setBooking(booking);
			}
		}
		else
			throw new NoRecordAvailableException("Passengers must be selected to create booking");
		
		if(booking.getPayment()!=null)
		{
			int numberOfPassengers=booking.getPassengers().size();
			double ticketPrice=booking.getFlight().getPrice();
			
			booking.getPayment().setAmount(ticketPrice * numberOfPassengers);
			booking.getPayment().setBooking(booking);
		}
		else
			throw new NoRecordAvailableException("Payment must be done to create booking");
		
		return bookingRepository.save(booking);
		
	}
	
	//Fetch all bookings
	public List<Booking> getAllBookings()
	{
		List<Booking> bookings=bookingRepository.findAll();
		if(bookings.isEmpty())
		{
			throw new NoRecordAvailableException("No Booking Records found");
		}
		return bookings;
	}
	
	//Fetch booking by booking id
	public Booking getBookingById(Integer id)
	{
		Optional<Booking> opt=bookingRepository.findById(id);
		if(opt.isPresent())
			return opt.get();
		else
			throw new NoRecordAvailableException("No Booking found enter valid id");
	}
	
	//Fetch bookings by flight id
	public List<Booking> getBookingByFlightId(Integer flightId)
	{
		List<Booking> bookings=bookingRepository.findByFlightId(flightId);
		if(bookings.isEmpty())
			throw new NoRecordAvailableException("No Booking found by entered flight");
		else
			return bookings;
	}
	
	//Fetch bookings by date
	public List<Booking> getBookingByDate(LocalDate date)
	{
		List<Booking> bookings=bookingRepository.findByBookingDate(date);
		if(bookings.isEmpty())
			throw new NoRecordAvailableException("No booking found by entered date");
		else
			return bookings;
	}
	
	//Fetch bookings by status
	public List<Booking> getBookingByStatus(BookingStatus status)
	{
		List<Booking> bookings=bookingRepository.findByStatus(status);
		if(bookings.isEmpty())
			throw new NoRecordAvailableException("No booking found by entered status");
		else
			return bookings;
 	}
	
	//Fetch all passenger by booking id
	public List<Passenger> getAllPassengersInABooking(Integer bookingId)
	{
		List<Passenger> passengers=bookingRepository.getAllPassengersInABooking(bookingId);
		if(passengers.isEmpty())
			throw new NoRecordAvailableException("No passengers found since booking with entered id does not exists");
		else
			return passengers;
	}
	
	//Fetch payment details by booking id
	public Payment getPaymentDetailsOfABooking(Integer bookingId)
	{
		Optional<Booking> opt=bookingRepository.findById(bookingId);
		if(opt.isEmpty())
			throw new NoRecordAvailableException("Failed to retrieve payment details since entered booking id does not exists");
		
		return bookingRepository.getPaymentDetailsOfABooking(bookingId);
	}
	
	//Update booking status by booking id and booking status
	public Booking updateBookingStatus(Integer id,BookingStatus status)
	{
		Optional<Booking> opt=bookingRepository.findById(id);
		Booking booking=opt.get();
		if(opt.isPresent())
		{
			booking.setStatus(status);
			return bookingRepository.save(booking);
		}
		else
			throw new NoRecordAvailableException("Not able to update Booking Status Since Booking Id not existing in DB");
	}
	
	//Remove booking by booking id
	public String deleteBooking(Integer id)
	{
		Optional<Booking> booking=bookingRepository.findById(id);
		if(booking.isPresent())
		{
			
			bookingRepository.delete(booking.get());
			return "Booking Record with Id "+id+" Deleted Successfully";
		}
		
		throw new NoRecordAvailableException("Unable to delete booking since entered id not existing , Enter valid id to delete booking");
	}
	
	//pagination & sorting
	public Page<Booking> getAllBookingsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		Page<Booking> bookings=bookingRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName)));
		if(bookings.isEmpty())
			throw new NoRecordAvailableException("No Booking available");
			
		return bookings;
	}
}
