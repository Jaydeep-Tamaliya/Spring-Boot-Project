package com.bookmyflight.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyflight.dao.PaymentDao;
import com.bookmyflight.dto.ResponseStructure;
import com.bookmyflight.entity.Payment;
import com.bookmyflight.enums.ModeOfTransaction;
import com.bookmyflight.enums.PaymentStatus;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentDao paymentDao;
	
	//Record one payment
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(Payment payment)
	{
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Payment record saved successfully");
		response.setData(paymentDao.recordPayment(payment));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.CREATED);
	}
	
	//Fetch all payments
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment()
	{
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payments records retrieved successfully");
		response.setData(paymentDao.getAllPayment());
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	//Fetch payment by payment id
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id)
	{
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment details retrieved for payment id "+id);
		response.setData(paymentDao.getPaymentById(id));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	//Fetch payments by payment status
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus paymentStatus)
	{
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payments records retrieved successfully for payment status: "+paymentStatus);
		response.setData(paymentDao.getPaymentByStatus(paymentStatus));
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}

	//Fetch payments by mode of transaction
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(ModeOfTransaction modeOfTransaction)
	{
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payments records retrieved successfully for mode of transaction: "+modeOfTransaction);
		response.setData(paymentDao.getPaymentByModeOfTransaction(modeOfTransaction));
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	//Fetch payment by booking id
	public ResponseEntity<ResponseStructure<Payment>> getPaymentByBookingId(Integer id)
	{
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment details retrieved for booking id "+id);
		response.setData(paymentDao.getPaymentByBookingId(id));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	//Update payment status by payment id and payment status
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentByStatus(Integer id,PaymentStatus paymentStatus)
	{
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment details updated for payment id "+id);
		response.setData(paymentDao.updatePaymentStatus(id, paymentStatus));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	//Fetch payments where amount is greater than a particular value
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountGreaterThan(Double amount)
	{
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payments records retrieved where actual payment amount is greater than entered payment amount");
		response.setData(paymentDao.getPaymentWhereAmountGreaterThan(amount));
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	//pagination & sorting
	public ResponseEntity<ResponseStructure<Page<Payment>>> getAllPaymentsByPaginationAndSorting(Integer pageNumber,Integer pageSize,String fieldName)
	{
		ResponseStructure<Page<Payment>> response=new ResponseStructure<Page<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payments fetched for Page Number: "+(pageNumber+1)+" sorted by "+fieldName);
		response.setData(paymentDao.getAllPaymentsByPaginationAndSorting(pageNumber, pageSize, fieldName));
		
		return new ResponseEntity<ResponseStructure<Page<Payment>>>(response,HttpStatus.OK);
	}
	
}
