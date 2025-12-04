package com.bookmyflight.controller;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Booking;
import com.bookmyflight.entity.Passenger;
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.BookingStatus;
import com.bookmyflight.service.BookingService;


@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	//Create a one booking
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking)
	{
		return bookingService.createBooking(booking);
	}
	
	//Fetch all bookings
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings()
	{
		return bookingService.getAllBookings();
	}
	
	//Fetch booking by booking id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id)
	{
		return bookingService.getBookingById(id);
	}
	
	//Fetch bookings by flight id
	@GetMapping("/flight/{flightId}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlight(@PathVariable Integer flightId)
	{
		return bookingService.getBookingByFlightId(flightId);
	}
	
	//Fetch bookings by date
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDate date)
	{
		return bookingService.getBookingByDate(date);
	}
	
	//Fetch bookings by status
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable BookingStatus status)
	{
		return bookingService.getBookingByStatus(status);
	}
	
	//Fetch all passenger by booking id
	@GetMapping("/{bookingId}/passengers")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(@PathVariable Integer bookingId)
	{
		return bookingService.getAllPassengersInABooking(bookingId);
	}
	
	//Fetch payment details by booking id
	@GetMapping("/{bookingId}/payment")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsOfABooking(@PathVariable Integer bookingId)
	{
		return bookingService.getPaymentDetailsOfABooking(bookingId);
	}
	
	//Update booking status by booking id and booking status
	@PatchMapping("/{id}/{status}")
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Integer id,@PathVariable BookingStatus status)
	{
		return bookingService.updateBookingStatus(id, status);
	}
	
	//Remove booking by booking id
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer id)
	{
		return bookingService.deleteBooking(id);
	}
	
	//pagination & sorting
	@GetMapping("/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getAllBookingsByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String fieldName)
	{
		return bookingService.getAllBookingsByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
}
