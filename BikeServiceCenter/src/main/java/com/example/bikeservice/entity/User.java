package com.example.bikeservice.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long userId;
   @Column(nullable = false, unique = true)
   private String email;
   @Column(nullable = false)
   private String name;
   @Column(nullable = false)
   private String password;
   @Column(nullable = false)
   private String role;   // ← MUST NOT BE NULL
   
   private String resetOtp;
   private LocalDateTime otpExpiryTime;

   public String getResetOtp() {
	return resetOtp;
}
   public void setResetOtp(String resetOtp) {
	this.resetOtp = resetOtp;
   }
   public LocalDateTime getOtpExpiryTime() {
	return otpExpiryTime;
   }
   public void setOtpExpiryTime(LocalDateTime otpExpiryTime) {
	this.otpExpiryTime = otpExpiryTime;
   }
   // getters and setters
   public Long getUserId() {
	return userId;
   }
   public void setUserId(Long userId) {
	this.userId = userId;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public String getPassword() {
	return password;
   }
   public void setPassword(String password) {
	this.password = password;
   }
   public String getRole() {
	return role;
   }
   public void setRole(String role) {
	this.role = role;
   }
   
}