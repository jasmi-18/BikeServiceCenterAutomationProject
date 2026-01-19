package com.example.bikeservice.dto.response;

public class LoginResponse {
	private String token;
	   private String role;
	   public String getToken() {
		   return token;
	   }
	   public String getRole() {
		   return role;
	   }
	   public LoginResponse(String token, String role) {
		
		this.token = token;
		this.role = role;
	   }
	   

}
