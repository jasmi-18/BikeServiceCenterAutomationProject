package com.example.bikeservice.dto.request;
public class DeliveryCreateRequest {
   private Long serviceRequestId;
   private String agentName;
   private String deliveryAddress;
   // getters & setters
   public Long getServiceRequestId() {
	return serviceRequestId;
   }
   public void setServiceRequestId(Long serviceRequestId) {
	this.serviceRequestId = serviceRequestId;
   }
   public String getAgentName() {
	return agentName;
   }
   public void setAgentName(String agentName) {
	this.agentName = agentName;
   }
   public String getDeliveryAddress() {
	return deliveryAddress;
   }
   public void setDeliveryAddress(String deliveryAddress) {
	this.deliveryAddress = deliveryAddress;
   }
   
   
}