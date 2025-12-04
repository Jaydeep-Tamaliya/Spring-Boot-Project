package com.bookmyflight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.ModeOfTransaction;
import com.bookmyflight.enums.PaymentStatus;
import com.bookmyflight.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	//Record one payment
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(Payment payment)
	{
		return paymentService.recordPayment(payment);
	}
	
	//Fetch all payments
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment()
	{
		return paymentService.getAllPayment();
	}
	
	//Fetch payment by payment id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id)
	{
		return paymentService.getPaymentById(id);
	}
	
	//Fetch payments by payment status
	@GetMapping("/status/{paymentStatus}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable PaymentStatus paymentStatus)
	{
		return paymentService.getPaymentByStatus(paymentStatus);
	}
	
	//Fetch payments by mode of transaction
	@GetMapping("/mode/{modeOfTransaction}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(@PathVariable ModeOfTransaction modeOfTransaction)
	{
		return paymentService.getPaymentByModeOfTransaction(modeOfTransaction);
	}
	
	//Fetch payment by booking id
	@GetMapping("/booking/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentByBookingId(@PathVariable Integer id)
	{
		return paymentService.getPaymentByBookingId(id);
	}
	
	//Update payment status by payment id and payment status
	@PatchMapping("/{id}/{paymentStatus}")
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentByStatus(@PathVariable Integer id,@PathVariable PaymentStatus paymentStatus)
	{
		return paymentService.updatePaymentByStatus(id, paymentStatus);
	}
	
	//Fetch payments where amount is greater than a particular value
	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountGreaterThan(@PathVariable Double amount)
	{
		return paymentService.getPaymentWhereAmountGreaterThan(amount);
	}
	
	//pagination & sorting
	@GetMapping("/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getAllPaymentsByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String fieldName)
	{
		return paymentService.getAllPaymentsByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
}
