package com.example.bikeservice.dto.request;

public class EstimationCreateRequest {
	   private Long serviceRequestId;
	   private Double amount;
	   private String remarks;
	   // getters & setters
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
	   public String getRemarks() {
		   return remarks;
	   }
	   public void setRemarks(String remarks) {
		   this.remarks = remarks;
	   }
	   
	}