package com.example.bikeservice.service;

import com.example.bikeservice.entity.Payment;

import com.example.bikeservice.entity.ServiceRequest;

import com.example.bikeservice.repository.PaymentRepository;

import com.example.bikeservice.repository.ServiceRequestRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final ServiceRequestRepository serviceRequestRepository;

    public PaymentService(PaymentRepository paymentRepository,

                          ServiceRequestRepository serviceRequestRepository) {

        this.paymentRepository = paymentRepository;

        this.serviceRequestRepository = serviceRequestRepository;

    }

    // ============================

    // USER – MAKE PAYMENT

    // ============================

    public Payment makePayment(Long serviceRequestId,

                               Double amount,

                               String paymentMode) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        Payment payment = new Payment();

        payment.setServiceRequest(request);

        payment.setAmount(amount);

        payment.setPaymentMode(paymentMode);

        payment.setStatus("PAID");

        return paymentRepository.save(payment);

    }

    // ============================

    // USER / ADMIN – VIEW PAYMENT

    // ============================

    public Payment getPayment(Long serviceRequestId) {

        return paymentRepository

                .findByServiceRequest_ServiceRequestId(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Payment not found"));

    }

    // ============================

    // USER – PAYMENT HISTORY

    // ============================

    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();

    }

    // ============================

    // ADMIN – REFUND PAYMENT

    // ============================

    public void refundPayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)

                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("REFUNDED");

        paymentRepository.save(payment);

    }

}
 