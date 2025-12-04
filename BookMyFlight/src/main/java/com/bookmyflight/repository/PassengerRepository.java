package com.bookmyflight.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bookmyflight.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer>{

	//Fetch passenger by contact number
	public Optional<Passenger> findByContactNumber(Long contactNumber);
	
}
