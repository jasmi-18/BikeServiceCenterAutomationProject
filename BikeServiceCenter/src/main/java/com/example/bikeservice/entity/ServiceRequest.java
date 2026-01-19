package com.example.bikeservice.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity

@Table(name = "service_request")

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class ServiceRequest {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long serviceRequestId;

    // One service belongs to one bike

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "bike_id", nullable = false)

    @JsonIgnore

    private Bike bike;

    // One service belongs to one user

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "user_id", nullable = false)

    @JsonIgnore

    private User user;

    @Column(nullable = false)

    private String pickupAddress;

    private LocalDate pickupDate;

    private Integer otp;

    @Enumerated(EnumType.STRING)

    @Column(nullable = false)

    private ServiceStatus status;

    // getters & setters (unchanged)


 
    // ================= Getters & Setters =================

    public Long getServiceRequestId() {

        return serviceRequestId;

    }

    public void setServiceRequestId(Long serviceRequestId) {

        this.serviceRequestId = serviceRequestId;

    }

    public Bike getBike() {

        return bike;

    }

    public void setBike(Bike bike) {

        this.bike = bike;

    }

    public User getUser() {

        return user;

    }

    public void setUser(User user) {

        this.user = user;

    }

    public String getPickupAddress() {

        return pickupAddress;

    }

    public void setPickupAddress(String pickupAddress) {

        this.pickupAddress = pickupAddress;

    }

    public LocalDate getPickupDate() {

        return pickupDate;

    }

    public void setPickupDate(LocalDate pickupDate) {

        this.pickupDate = pickupDate;

    }

    public Integer getOtp() {

        return otp;

    }

    public void setOtp(Integer otp) {

        this.otp = otp;

    }

    public ServiceStatus getStatus() {

        return status;

    }

    public void setStatus(ServiceStatus status) {

        this.status = status;

    }

}
 