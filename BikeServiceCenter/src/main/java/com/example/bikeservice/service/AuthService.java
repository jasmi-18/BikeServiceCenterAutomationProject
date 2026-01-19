package com.example.bikeservice.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bikeservice.dto.request.LoginRequest;
import com.example.bikeservice.dto.request.RegisterRequest;
import com.example.bikeservice.dto.response.LoginResponse;
import com.example.bikeservice.entity.User;
import com.example.bikeservice.repository.UserRepository;
import com.example.bikeservice.security.JwtUtil;

@Service

public class AuthService {

    @Autowired

    private UserRepository userRepository;

    @Autowired

    private PasswordEncoder passwordEncoder;

    @Autowired

    private JwtUtil jwtUtil;


    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email already exists");

        }

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole("ROLE_USER"); // USER / ADMIN

        userRepository.save(user);

    }


    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())

                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {

            throw new RuntimeException("Invalid email or password");

        }

        String token = jwtUtil.generateToken(

                user.getEmail(),

                user.getRole()

        );

        return new LoginResponse(token, user.getRole());

    }
 // ================= FORGOT PASSWORD =================

    public void forgotPassword(String email) {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() -> new RuntimeException("Email not registered"));

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        user.setResetOtp(otp);

        user.setOtpExpiryTime(LocalDateTime.now().plusMinutes(10));

        userRepository.save(user);

        // For development (no email)

        System.out.println("RESET OTP = " + otp);

    }


    // ================= RESET PASSWORD =================

    public void resetPassword(String email, String otp, String newPassword) {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResetOtp() == null ||

            !user.getResetOtp().equals(otp)) {

            throw new RuntimeException("Invalid OTP");

        }

        if (user.getOtpExpiryTime().isBefore(LocalDateTime.now())) {

            throw new RuntimeException("OTP expired");

        }

        user.setPassword(passwordEncoder.encode(newPassword));

        user.setResetOtp(null);

        user.setOtpExpiryTime(null);

        userRepository.save(user);

    }
     
    
    

}
 