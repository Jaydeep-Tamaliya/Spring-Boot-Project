package com.bookmyflight.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.ModeOfTransaction;
import com.bookmyflight.enums.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{

	//Fetch payments by payment status
	public List<Payment> findByPaymentStatus(PaymentStatus paymentStatus);
	//Fetch payments by mode of transaction
	public List<Payment> findByModeOfTransaction(ModeOfTransaction modeOfTransaction);
	//Fetch payment by booking id
	public Optional<Payment> findByBookingId(Integer id);
	//Fetch payments where amount is greater than a particular value
	public List<Payment> findByAmountGreaterThan(Double amount);
}
