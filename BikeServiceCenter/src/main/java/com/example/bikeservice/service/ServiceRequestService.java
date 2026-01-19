package com.example.bikeservice.service;

import java.time.LocalDate;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Service;

import com.example.bikeservice.dto.response.ServiceResponseDto;

import com.example.bikeservice.entity.Bike;

import com.example.bikeservice.entity.ServiceRequest;

import com.example.bikeservice.entity.ServiceStatus;

import com.example.bikeservice.entity.User;

import com.example.bikeservice.repository.BikeRepository;

import com.example.bikeservice.repository.ServiceRequestRepository;

import com.example.bikeservice.repository.UserRepository;

@Service

public class ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;

    private final BikeRepository bikeRepository;

    private final UserRepository userRepository;

    public ServiceRequestService(ServiceRequestRepository serviceRequestRepository,

                                 BikeRepository bikeRepository,

                                 UserRepository userRepository) {

        this.serviceRequestRepository = serviceRequestRepository;

        this.bikeRepository = bikeRepository;

        this.userRepository = userRepository;

    }

    // =====================================================

    // Utility : Get Logged-in User

    // =====================================================

    private User getLoggedInUser() {

        Authentication authentication = SecurityContextHolder

                .getContext()

                .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)

                .orElseThrow(() -> new RuntimeException("User not found"));

    }

    // =====================================================

    // 1. Book Service

    // =====================================================

    public ServiceRequest bookService(Long bikeId, String pickupAddress) {

        User user = getLoggedInUser();

        Bike bike = bikeRepository.findById(bikeId)

                .orElseThrow(() -> new RuntimeException("Bike not found"));

        if (!bike.getUser().getUserId().equals(user.getUserId())) {

            throw new RuntimeException("Bike does not belong to logged-in user");

        }

        ServiceRequest serviceRequest = new ServiceRequest();

        serviceRequest.setBike(bike);

        serviceRequest.setUser(user);

        serviceRequest.setPickupAddress(pickupAddress);

        serviceRequest.setPickupDate(LocalDate.now());

        serviceRequest.setStatus(ServiceStatus.PICKUP_REQUESTED);

        return serviceRequestRepository.save(serviceRequest);

    }

    // =====================================================

    // 2. View My Services

    // =====================================================

    public List<ServiceResponseDto> viewMyServices() {

        User user = getLoggedInUser();

        return serviceRequestRepository.findByUser(user)

                .stream()

                .map(sr -> {

                    ServiceResponseDto dto = new ServiceResponseDto();

                    dto.setServiceRequestId(sr.getServiceRequestId());

                    dto.setBikeId(sr.getBike().getBikeId());

                    dto.setPickupAddress(sr.getPickupAddress());

                    dto.setStatus(sr.getStatus().name());

                    return dto;

                })

                .collect(Collectors.toList());

    }

    // =====================================================

    // 3. Get Service by ID

    // =====================================================

    public ServiceRequest getServiceById(Long serviceRequestId) {

        User user = getLoggedInUser();

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        if (!request.getUser().getUserId().equals(user.getUserId())) {

            throw new RuntimeException("Unauthorized access");

        }

        return request;

    }

    // =====================================================

    // 4. Cancel Service

    // =====================================================

    public void cancelService(Long serviceRequestId) {

        ServiceRequest request = getServiceById(serviceRequestId);

        if (request.getStatus() == ServiceStatus.SERVICE_DONE) {

            throw new RuntimeException("Cannot cancel completed service");

        }

        request.setStatus(ServiceStatus.CANCELLED);

        serviceRequestRepository.save(request);

    }

    // =====================================================

    // 5. Reschedule Service

    // =====================================================

    public void rescheduleService(Long serviceRequestId, LocalDate newPickupDate) {

        ServiceRequest request = getServiceById(serviceRequestId);

        if (request.getStatus() == ServiceStatus.SERVICE_DONE) {

            throw new RuntimeException("Cannot reschedule completed service");

        }

        request.setPickupDate(newPickupDate);

        serviceRequestRepository.save(request);

    }

    // =====================================================

    // 6. View Active Services

    // =====================================================

    public List<ServiceRequest> viewActiveServices() {

        return serviceRequestRepository.findByStatusIn(

                List.of(

                        ServiceStatus.PICKUP_REQUESTED,

                        ServiceStatus.PICKED_FROM_LOCATION,

                        ServiceStatus.UNDER_SERVICE

                )

        );

    }

    // =====================================================

    // 7. Update Service Status (Admin / System)

    // =====================================================

    public void updateServiceStatus(Long serviceRequestId, ServiceStatus status) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        request.setStatus(status);

        serviceRequestRepository.save(request);

    }

    // =====================================================

    // 8. Get Current Status

    // =====================================================

    public ServiceStatus getCurrentStatus(Long serviceRequestId) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        return request.getStatus();

    }

    // =====================================================

    // 9. Live Track Service

    // =====================================================

    public ServiceRequest liveTrack(Long serviceRequestId) {

        return serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

    }
    
    
    //otp
 // ==================================================

 // 10. Generate OTP for Service Pickup

 // ==================================================

 public Integer generateOtp(Long serviceRequestId) {

     User user = getLoggedInUser();

     ServiceRequest request = serviceRequestRepository

             .findById(serviceRequestId)

             .orElseThrow(() -> new RuntimeException("Service request not found"));

     // Ownership check

     if (!request.getUser().getUserId().equals(user.getUserId())) {

         throw new RuntimeException("Unauthorized access");

     }

     // Status validation

     if (request.getStatus() != ServiceStatus.PICKUP_REQUESTED) {

         throw new RuntimeException("OTP can only be generated for pickup requested services");

     }

     // Generate 4-digit OTP

     int otp = 1000 + new java.util.Random().nextInt(9000);

     request.setOtp(otp);

     serviceRequestRepository.save(request);

     return otp;

 }
  //verifyotp
 
 public void verifyOtp(Long serviceRequestId, Integer otp) {
	   User user = getLoggedInUser();
	   ServiceRequest request = serviceRequestRepository
	           .findById(serviceRequestId)
	           .orElseThrow(() -> new RuntimeException("Service request not found"));
	   // Ownership check
	   if (!request.getUser().getUserId().equals(user.getUserId())) {
	       throw new RuntimeException("Unauthorized access");
	   }
	   // Status check
	   if (request.getStatus() != ServiceStatus.PICKUP_REQUESTED) {
	       throw new RuntimeException("OTP verification not allowed at this stage");
	   }
	   // OTP existence check
	   if (request.getOtp() == null) {
	       throw new RuntimeException("OTP not generated yet");
	   }
	   // OTP match check
	   if (!request.getOtp().equals(otp)) {
	       throw new RuntimeException("Invalid OTP");
	   }
	   // OTP verified successfully
	   request.setStatus(ServiceStatus.PICKED_FROM_LOCATION);
	   // Clear OTP after use
	   request.setOtp(null);
	   serviceRequestRepository.save(request);
	}
 
    
    

}
 