package com.example.bikeservice.dto.request;
public class BookServiceRequest {
   private Long bikeId;
   private String pickupAddress;
   // getters and setters
   public Long getBikeId() {
	return bikeId;
   }
   public void setBikeId(Long bikeId) {
	this.bikeId = bikeId;
   }
   public String getPickupAddress() {
	return pickupAddress;
   }
   public void setPickupAddress(String pickupAddress) {
	this.pickupAddress = pickupAddress;
   }
   
}
