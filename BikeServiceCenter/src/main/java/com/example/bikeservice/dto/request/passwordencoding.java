package com.example.bikeservice.dto.request;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class passwordencoding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(
		           new BCryptPasswordEncoder().encode("admin123")
		       );

	}

}
