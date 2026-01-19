package com.example.bikeservice.dto.request;

public class PaymentRequest {
	   private Long serviceRequestId;
	   private Double amount;
	   private String paymentMode;
	   public Long getServiceRequestId() {
		   return serviceRequestId;
	   }
	   public void setServiceRequestId(Long serviceRequestId) {
		   this.serviceRequestId = serviceRequestId;
	   }
	   public Double getAmount() {
		   return amount;
	   }
	   public void setAmount(Double amount) {
		   this.amount = amount;
	   }
	   public String getPaymentMode() {
		   return paymentMode;
	   }
	   public void setPaymentMode(String paymentMode) {
		   this.paymentMode = paymentMode;
	   }
	   
	}