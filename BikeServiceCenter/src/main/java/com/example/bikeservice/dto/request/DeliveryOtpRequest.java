package com.example.bikeservice.dto.request;
public class DeliveryOtpRequest {
   private Long serviceRequestId;
   private String otp;
   // getters & setters
   public Long getServiceRequestId() {
	return serviceRequestId;
   }
   public void setServiceRequestId(Long serviceRequestId) {
	this.serviceRequestId = serviceRequestId;
   }
   public String getOtp() {
	return otp;
   }
   public void setOtp(String otp) {
	this.otp = otp;
   }
   
}