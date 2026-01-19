package com.example.bikeservice.service;

import com.example.bikeservice.entity.Delivery;

import com.example.bikeservice.entity.ServiceRequest;

import com.example.bikeservice.repository.DeliveryRepository;

import com.example.bikeservice.repository.ServiceRequestRepository;

import org.springframework.stereotype.Service;

import java.util.List;

import java.util.Random;

@Service

public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    private final ServiceRequestRepository serviceRequestRepository;

    public DeliveryService(DeliveryRepository deliveryRepository,

                           ServiceRequestRepository serviceRequestRepository) {

        this.deliveryRepository = deliveryRepository;

        this.serviceRequestRepository = serviceRequestRepository;

    }

    // ============================

    // ADMIN – CREATE DELIVERY (OTP GENERATED HERE)

    // ============================

    public Delivery createDelivery(Long serviceRequestId,

                                   String agentName,

                                   String deliveryAddress) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        Delivery delivery = new Delivery();

        delivery.setServiceRequest(request);

        delivery.setAgentName(agentName);

        delivery.setDeliveryAddress(deliveryAddress);

        delivery.setStatus("CREATED");

        // 🔑 OTP generation

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        delivery.setOtp(otp);

        System.out.println("DELIVERY OTP : " + otp);

        return deliveryRepository.save(delivery);

    }

    // ============================

    // USER – VIEW DELIVERY

    // ============================

    public Delivery getDelivery(Long serviceRequestId) {

        return deliveryRepository

                .findByServiceRequest_ServiceRequestId(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Delivery not found"));

    }

    // ============================

    // USER – VERIFY OTP

    // ============================

    public void verifyOtp(Long serviceRequestId, String otp) {

        Delivery delivery = getDelivery(serviceRequestId);

        if (!delivery.getOtp().equals(otp)) {

            throw new RuntimeException("Invalid OTP");

        }

        delivery.setStatus("DELIVERED");

        deliveryRepository.save(delivery);

    }

    // ============================

    // ADMIN – UPDATE DELIVERY STATUS (OPTIONAL)

    // ============================

    public void updateStatus(Long serviceRequestId, String status) {

        Delivery delivery = getDelivery(serviceRequestId);

        delivery.setStatus(status);

        deliveryRepository.save(delivery);

    }

    // ============================

    // ADMIN – VIEW ALL DELIVERIES

    // ============================

    public List<Delivery> getAllDeliveries() {

        return deliveryRepository.findAll();

    }

}
 