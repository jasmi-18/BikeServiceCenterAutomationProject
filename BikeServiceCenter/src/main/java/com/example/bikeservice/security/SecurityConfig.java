package com.example.bikeservice.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



@Configuration

@EnableWebSecurity

public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {

        this.jwtFilter = jwtFilter;

    }

    @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->

                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)

            )

            .authorizeHttpRequests(auth -> auth

                // =========================

                // PUBLIC (NO AUTH)

                // =========================

                .requestMatchers(

                    "/auth/register",

                    "/auth/login",

                    "/auth/forgot-password",

                    "/auth/reset-password"

                ).permitAll()

                
                // =========================

                // ADMIN ENDPOINTS

                // =========================
                .requestMatchers(

                    // SERVICE MANAGEMENT

                    "/service/active",

                    "/service/update-status",

                    // ESTIMATION (ADMIN SIDE)

                    "/estimation/create",

                    "/estimation/update/**",

                    "/estimation/all",
                    // DELIVERY
                    "/delivery/create",
                    "/delivery/status",
                    "/delivery/all",
                    // PAYMENT

                    
                    "/payment/history",
                   
                    "/payment/refund/**",
                    //notification
                    "/notification/send"

                ).hasRole("ADMIN")
                
             // =========================

                // USER ENDPOINTS

                // =========================

                .requestMatchers(

                    // BIKE

                    "/bike/add",

                    "/bike/my",

                    "/bike/update/**",

                    // SERVICE REQUEST

                    "/service/book",

                    "/service/{id}",

                    "/service/my-services",

                    "/service/cancel/**",

                    "/service/reschedule/**",
                    "/status/{serviceRequestId}",
                    "/track/live/{serviceRequestId}",

                    // ESTIMATION (USER SIDE)

                    "/estimation/{serviceRequestId}",

                    "/estimation/approve",

                    "/estimation/reject",
                    "/delivery/{serviceRequestId}",
                    "/delivery/verify",

                    // PAYMENT

                    "/payment/pay",
                    
                    "/payment/{serviceRequestId}",

                    // NOTIFICATION / REMINDER

                    "/notification/my-notifications",
                    "/notification/read/**",
                    "/reminder/enable",
                    "/reminder/disable/**"

                    

                ).hasRole("USER")


                // =========================

                // EVERYTHING ELSE

                // =========================

                .anyRequest().authenticated()

            )

            // JWT FILTER

            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }

    // =========================

    // PASSWORD ENCODER

    // =========================

    @Bean

    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

    // =========================

    // AUTH MANAGER

    // =========================

    @Bean

    public AuthenticationManager authenticationManager(

            AuthenticationConfiguration config) throws Exception {

        return config.getAuthenticationManager();

    }

}
 