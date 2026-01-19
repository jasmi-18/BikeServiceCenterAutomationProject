package com.example.bikeservice.dto.request;

public class UpdateBikeRequest {
	   private String bikeName;
	   private String model;
	   private String numberPlate;
	   // getters & setters
	   public String getBikeName() {
		   return bikeName;
	   }
	   public void setBikeName(String bikeName) {
		   this.bikeName = bikeName;
	   }
	   public String getModel() {
		   return model;
	   }
	   public void setModel(String model) {
		   this.model = model;
	   }
	   public String getNumberPlate() {
		   return numberPlate;
	   }
	   public void setNumberPlate(String numberPlate) {
		   this.numberPlate = numberPlate;
	   }
	   
	}