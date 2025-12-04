package com.bookmyflight.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.ModeOfTransaction;
import com.bookmyflight.enums.PaymentStatus;
import com.bookmyflight.exception.IdNotFoundException;
import com.bookmyflight.exception.NoRecordAvailableException;
import com.bookmyflight.repository.PaymentRepository;

@Repository
public class PaymentDao {

	@Autowired
	private PaymentRepository paymentRepository;
	
	//Record one payment
	public Payment recordPayment(Payment payment)
	{
		return paymentRepository.save(payment);
	}

	//Fetch all payments
	public List<Payment> getAllPayment()
	{
		List<Payment> payments=paymentRepository.findAll();
		if(payments.isEmpty())
			throw new NoRecordAvailableException("No Payment records found");
		
		return payments;
	}
	
	//Fetch payment by payment id
	public Payment getPaymentById(Integer id)
	{
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isEmpty())
			throw new IdNotFoundException("Payment details not found for id "+id);
		
		return opt.get();
	}
	
	//Fetch payments by payment status
	public List<Payment> getPaymentByStatus(PaymentStatus paymentStatus)
	{
		List<Payment> payments=paymentRepository.findByPaymentStatus(paymentStatus);
		if(payments.isEmpty())
			throw new NoRecordAvailableException("No Payment records found for payment status: "+paymentStatus);
		
		return payments;
	}
	
	//Fetch payments by mode of transaction
	public List<Payment> getPaymentByModeOfTransaction(ModeOfTransaction modeOfTransaction)
	{
		List<Payment> payments=paymentRepository.findByModeOfTransaction(modeOfTransaction);
		if(payments.isEmpty())
			throw new NoRecordAvailableException("No Payment records found for mode of transaction: "+modeOfTransaction);
		
		return payments;
	}
	
	//Fetch payment by booking id
	public Payment getPaymentByBookingId(Integer id)
	{
		Optional<Payment> payment=paymentRepository.findByBookingId(id);
		if(payment.isEmpty())
			throw new NoRecordAvailableException("No Payment Found For Booking id: "+id);
		
		return payment.get();
		
	}
	
	//Update payment status by payment id and payment status
	public Payment updatePaymentStatus(Integer id,PaymentStatus paymentStatus)
	{
		Optional<Payment> payment=paymentRepository.findById(id);
		if(payment.isEmpty())
			throw new IdNotFoundException("Unable to update payment status enter valid payment id to update payment status");
		
		Payment updatePayment=payment.get();
		updatePayment.setPaymentStatus(paymentStatus);
		
		return paymentRepository.save(updatePayment);
	}
	
	//Fetch payments where amount is greater than a particular value
	public List<Payment> getPaymentWhereAmountGreaterThan(Double amount)
	{
		List<Payment> payments=paymentRepository.findByAmountGreaterThan(amount);
		if(payments.isEmpty())
			throw new NoRecordAvailableException("No payment record found where entered payment amount is greater than "+amount);
		
		return payments;
	}
	
	//pagination & sorting
	public Page<Payment> getAllPaymentsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		Page<Payment> payments=paymentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName)));
		if(payments.isEmpty())
			throw new NoRecordAvailableException("No Payment available");
				
		return payments;
	}
}
