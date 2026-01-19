package com.example.bikeservice.dto.request;
public class DeliveryStatusRequest {
   private Long serviceRequestId;
   private String status;
   // getters & setters
   public Long getServiceRequestId() {
	return serviceRequestId;
   }
   public void setServiceRequestId(Long serviceRequestId) {
	this.serviceRequestId = serviceRequestId;
   }
   public String getStatus() {
	return status;
   }
   public void setStatus(String status) {
	this.status = status;
   }
   
}