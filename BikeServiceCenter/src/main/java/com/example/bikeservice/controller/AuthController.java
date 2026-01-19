package com.example.bikeservice.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.ForgotPasswordRequest;
import com.example.bikeservice.dto.request.LoginRequest;
import com.example.bikeservice.dto.request.RegisterRequest;
import com.example.bikeservice.dto.request.ResetPasswordRequest;
import com.example.bikeservice.dto.response.CommonResponse;
import com.example.bikeservice.dto.response.LoginResponse;
import com.example.bikeservice.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
   @Autowired
   private AuthService authService;
   @PostMapping("/login")
   public LoginResponse login(@RequestBody LoginRequest request) {
       return authService.login(request);
   }
   @PostMapping("/register")
   public CommonResponse register(@RequestBody RegisterRequest request) {
       authService.register(request);
       return new CommonResponse("Registration successful");
   }
   @PostMapping("/forgot-password")
   public String forgotPassword(@RequestBody ForgotPasswordRequest request) {
      authService.forgotPassword(request.getEmail());
      return "OTP sent successfully";
   }
   @PostMapping("/reset-password")
   public String resetPassword(@RequestBody ResetPasswordRequest request) {
      authService.resetPassword(
              request.getEmail(),
              request.getOtp(),
              request.getNewPassword()
      );
      return "Password reset successful";
   }
   
   
}