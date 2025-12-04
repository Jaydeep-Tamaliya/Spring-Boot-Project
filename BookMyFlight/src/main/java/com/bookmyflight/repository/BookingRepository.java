package com.bookmyflight.repository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.bookmyflight.entity.Booking;
import com.bookmyflight.entity.Passenger;
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Integer>{

	//Fetch bookings by flight id
	public List<Booking> findByFlightId(Integer flightId);
	
	//Fetch bookings by date
	public List<Booking> findByBookingDate(LocalDate date);
	
	//Fetch bookings by status
	public List<Booking> findByStatus(BookingStatus status);
	
	//Fetch all passengers in a booking
	@Query("select b.passengers from Booking b where b.id=:bookingId")
	public List<Passenger> getAllPassengersInABooking(Integer bookingId);
	
	//Fetch payment details of a booking
	@Query("select b.payment from Booking b where b.id=:bookingId")
	public Payment getPaymentDetailsOfABooking(Integer bookingId);
	
	
}
