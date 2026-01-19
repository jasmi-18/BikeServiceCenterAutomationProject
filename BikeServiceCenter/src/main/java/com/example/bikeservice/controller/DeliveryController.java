package com.example.bikeservice.controller;

import com.example.bikeservice.dto.request.DeliveryCreateRequest;

import com.example.bikeservice.dto.request.DeliveryOtpRequest;

import com.example.bikeservice.dto.request.DeliveryStatusRequest;

import com.example.bikeservice.entity.Delivery;

import com.example.bikeservice.service.DeliveryService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/delivery")

public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {

        this.deliveryService = deliveryService;

    }

    // ADMIN

    @PostMapping("/create")

    public Delivery create(@RequestBody DeliveryCreateRequest request) {

        return deliveryService.createDelivery(

                request.getServiceRequestId(),

                request.getAgentName(),

                request.getDeliveryAddress()

        );

    }

    // USER

    @GetMapping("/{serviceRequestId}")

    public Delivery view(@PathVariable Long serviceRequestId) {

        return deliveryService.getDelivery(serviceRequestId);

    }

    // USER

    @PostMapping("/verify")

    public String verify(@RequestBody DeliveryOtpRequest request) {

        deliveryService.verifyOtp(request.getServiceRequestId(), request.getOtp());

        return "Delivery verified successfully";

    }

    // ADMIN

    @PutMapping("/status")

    public String updateStatus(@RequestBody DeliveryStatusRequest request) {

        deliveryService.updateStatus(

                request.getServiceRequestId(),

                request.getStatus()

        );

        return "Delivery status updated";

    }

    // ADMIN

    @GetMapping("/all")

    public List<Delivery> all() {

        return deliveryService.getAllDeliveries();

    }

}
 