package com.example.bikeservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.BookServiceRequest;
import com.example.bikeservice.dto.response.ServiceResponseDto;
import com.example.bikeservice.entity.ServiceRequest;
import com.example.bikeservice.entity.ServiceStatus;
import com.example.bikeservice.service.ServiceRequestService;

@RestController

@RequestMapping("/service")

public class ServiceController {

    private final ServiceRequestService serviceRequestService;

    public ServiceController(ServiceRequestService serviceRequestService) {

        this.serviceRequestService = serviceRequestService;

    }

    // =====================================================

    // 1. Book Service

    // POST /service/book

    // =====================================================

    
    // =====================================================
    @PostMapping("/book")
    public ResponseEntity<ServiceRequest> bookService(
           @RequestBody BookServiceRequest request
    ) {
       ServiceRequest serviceRequest =
               serviceRequestService.bookService(
                       request.getBikeId(),
                       request.getPickupAddress()
               );
       return ResponseEntity.ok(serviceRequest);
    }
    // 2. View My Services

    // GET /service/my-services

    // =====================================================

    @GetMapping("/my-services")

    public ResponseEntity<List<ServiceResponseDto>> viewMyServices() {

        return ResponseEntity.ok(

                serviceRequestService.viewMyServices()

        );

    }

    // =====================================================

    // 3. Get Service by ID

    // GET /service/{serviceRequestId}

    // =====================================================

    @GetMapping("/{serviceRequestId}")

    public ResponseEntity<ServiceRequest> getServiceById(

            @PathVariable Long serviceRequestId

    ) {

        return ResponseEntity.ok(

                serviceRequestService.getServiceById(serviceRequestId)

        );

    }

    // =====================================================

    // 4. Cancel Service

    // POST /service/cancel/{serviceRequestId}

    // =====================================================

    @PostMapping("/cancel/{serviceRequestId}")

    public ResponseEntity<String> cancelService(

            @PathVariable Long serviceRequestId

    ) {

        serviceRequestService.cancelService(serviceRequestId);

        return ResponseEntity.ok("Service cancelled successfully");

    }

    // =====================================================

    // 5. Reschedule Service

    // POST /service/reschedule/{serviceRequestId}

    // =====================================================

    @PostMapping("/reschedule/{serviceRequestId}")

    public ResponseEntity<String> rescheduleService(

            @PathVariable Long serviceRequestId,

            @RequestParam

            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)

            LocalDate newPickupDate

    ) {

        serviceRequestService.rescheduleService(serviceRequestId, newPickupDate);

        return ResponseEntity.ok("Service rescheduled successfully");

    }

    // =====================================================

    // 6. View Active Services

    // GET /service/active

    // =====================================================

    @GetMapping("/active")

    public ResponseEntity<List<ServiceRequest>> viewActiveServices() {

        return ResponseEntity.ok(

                serviceRequestService.viewActiveServices()

        );

    }

    // =====================================================

    // 7. Update Service Status (Admin / System)

    // POST /service/update-status

    // =====================================================

    @PostMapping("/update-status")

    public ResponseEntity<String> updateServiceStatus(

            @RequestParam Long serviceRequestId,

            @RequestParam ServiceStatus status

    ) {

        serviceRequestService.updateServiceStatus(serviceRequestId, status);

        return ResponseEntity.ok("Service status updated");

    }

    // =====================================================

    // 8. Get Current Status

    // GET /service/status/{serviceRequestId}

    // =====================================================

    @GetMapping("/status/{serviceRequestId}")

    public ResponseEntity<ServiceStatus> getCurrentStatus(

            @PathVariable Long serviceRequestId

    ) {

        return ResponseEntity.ok(

                serviceRequestService.getCurrentStatus(serviceRequestId)

        );

    }

    // =====================================================

    // 9. Live Track Service

    // GET /service/track/live/{serviceRequestId}

    // =====================================================

    @GetMapping("/track/live/{serviceRequestId}")

    public ResponseEntity<ServiceRequest> liveTrackService(

            @PathVariable Long serviceRequestId

    ) {

        return ResponseEntity.ok(

                serviceRequestService.liveTrack(serviceRequestId)

        );

    }
    
    //otp
    
    @PostMapping("/generate-otp/{serviceRequestId}")
    public ResponseEntity<Integer> generateOtp(
           @PathVariable Long serviceRequestId
    ) {
       return ResponseEntity.ok(
               serviceRequestService.generateOtp(serviceRequestId)
       );
    }
    //verifyotp
    
    @PostMapping("/verify-otp/{serviceRequestId}")
    public ResponseEntity<String> verifyOtp(
           @PathVariable Long serviceRequestId,
           @RequestParam Integer otp
    ) {
       serviceRequestService.verifyOtp(serviceRequestId, otp);
       return ResponseEntity.ok("OTP verified successfully. Bike picked up.");
    }
    
    
    

}
 