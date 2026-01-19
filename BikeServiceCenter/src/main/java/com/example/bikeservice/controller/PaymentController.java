package com.example.bikeservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.PaymentRequest;
import com.example.bikeservice.entity.Payment;
import com.example.bikeservice.service.PaymentService;

@RestController

@RequestMapping("/payment")

public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {

        this.paymentService = paymentService;

    }

    @GetMapping("/{serviceRequestId}")

    public Payment view(@PathVariable Long serviceRequestId) {

        return paymentService.getPayment(serviceRequestId);

    }

    @PostMapping("/pay")
    public Payment pay(@RequestBody PaymentRequest request) {
       return paymentService.makePayment(
           request.getServiceRequestId(),
           request.getAmount(),
           request.getPaymentMode()
       );
    }

    @GetMapping("/history")

    public List<Payment> history() {

        return paymentService.getAllPayments();

    }

    @PostMapping("/refund/{paymentId}")

    public String refund(@PathVariable Long paymentId) {

        paymentService.refundPayment(paymentId);

        return "Refund initiated";

    }

}
 