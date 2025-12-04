package com.bookmyflight.entity;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.bookmyflight.enums.ModeOfTransaction;
import com.bookmyflight.enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@CreationTimestamp
	private LocalDateTime paymentDate;
	
	private double amount;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ModeOfTransaction modeOfTransaction;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentStatus paymentStatus;
	
	@JoinColumn
	@OneToOne
	@JsonIgnore
	private Booking booking;
	
	
	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public ModeOfTransaction getModeOfTransaction() {
		return modeOfTransaction;
	}

	public void setModeOfTransaction(ModeOfTransaction modeOfTransaction) {
		this.modeOfTransaction = modeOfTransaction;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	
	
	
	
	
	
	
	
}
