package com.bookmyflight.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyflight.dao.BookingDao;
import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Booking;
import com.bookmyflight.entity.Passenger;
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.BookingStatus;


@Service
public class BookingService {
	
	@Autowired
	private BookingDao bookingDao;
	
	//Create a one booking
	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		 
		 ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		 response.setStatusCode(HttpStatus.CREATED.value());
		 response.setMessage("Booking created successfully");
		 response.setData(bookingDao.createBooking(booking));
		 
		 return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.CREATED);
		 
	}
	
	//Fetch all bookings
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings()
	{
		ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All booking details retrieved");
		response.setData(bookingDao.getAllBookings());
		
		return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.OK);
	}
	
	//Fetch booking by booking id
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id)
	{
		 ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		 response.setStatusCode(HttpStatus.OK.value());
		 response.setMessage("Booking details for ID: "+id+" retrieved successfully");
		 response.setData(bookingDao.getBookingById(id));
		 
		 return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.OK);
	}
	
	//Fetch bookings by flight id
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer flightId)
	{
		ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking details for flight id "+flightId+" retrieved successfully");
		response.setData(bookingDao.getBookingByFlightId(flightId));
		
		return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.OK);
	}
	
	//Fetch bookings by date
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDate date)
	{
		ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking details for date "+date+" retrieved successfully");
		response.setData(bookingDao.getBookingByDate(date));
		
		return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.OK);
	}
	
	//Fetch bookings by status
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status)
	{
		ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking details for status "+status+" retrieved successfully");
		response.setData(bookingDao.getBookingByStatus(status));
		
		return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.OK);
	}
	
	//Fetch all passenger by booking id
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(Integer bookingId)
	{
		ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passengers details retrieved successfully");
		response.setData(bookingDao.getAllPassengersInABooking(bookingId));
		
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	//Fetch payment details by booking id
	public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsOfABooking(Integer bookingId)
	{
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment details retrieved for booking id "+bookingId);
		response.setData(bookingDao.getPaymentDetailsOfABooking(bookingId));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	//Update booking status by booking id and booking status
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Integer id,BookingStatus status)
	{
		ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking status updated successfully for booking id "+id);
		response.setData(bookingDao.updateBookingStatus(id, status));
		
		return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.OK);
	}
	
	//Remove booking by booking id
	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id)
	{
		ResponseStructure<String> response=new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Success");
		response.setData(bookingDao.deleteBooking(id));
		
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
	}
	
	//pagination & sorting
	public ResponseEntity<ResponseStructure<Page<Booking>>> getAllBookingsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		ResponseStructure<Page<Booking>> response=new ResponseStructure<Page<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Bookings fetched for Page Number: "+(pageNumber+1)+" sorted by "+fieldName);
		response.setData(bookingDao.getAllBookingsByPaginationAndSorting(pageNumber, pageSize, fieldName));
		
		return new ResponseEntity<ResponseStructure<Page<Booking>>>(response,HttpStatus.OK);
	}
}
