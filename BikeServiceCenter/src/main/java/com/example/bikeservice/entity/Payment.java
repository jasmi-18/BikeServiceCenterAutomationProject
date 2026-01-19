package com.example.bikeservice.entity;

import jakarta.persistence.*;

@Entity

public class Payment {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long paymentId;

    private Double amount;

    private String status; // PAID, REFUNDED

    private String paymentMode; // CASH, UPI, CARD

    @OneToOne

    @JoinColumn(name = "service_request_id")

    private ServiceRequest serviceRequest;

    // ===== getters & setters =====

    public Long getPaymentId() {

        return paymentId;

    }

    public void setPaymentId(Long paymentId) {

        this.paymentId = paymentId;

    }

    public Double getAmount() {

        return amount;

    }

    public void setAmount(Double amount) {

        this.amount = amount;

    }

    public String getStatus() {

        return status;

    }

    public void setStatus(String status) {

        this.status = status;

    }

    public String getPaymentMode() {

        return paymentMode;

    }

    public void setPaymentMode(String paymentMode) {

        this.paymentMode = paymentMode;

    }

    public ServiceRequest getServiceRequest() {

        return serviceRequest;

    }

    public void setServiceRequest(ServiceRequest serviceRequest) {

        this.serviceRequest = serviceRequest;

    }

}
 