package com.example.bikeservice.dto.response;

public class ServiceResponseDto {

    private Long serviceRequestId;

    private String pickupAddress;

    private String status;

    private Long bikeId;

    private String bikeName;

    // ===== Getters & Setters =====

    public Long getServiceRequestId() {

        return serviceRequestId;

    }

    public void setServiceRequestId(Long serviceRequestId) {

        this.serviceRequestId = serviceRequestId;

    }

    public String getPickupAddress() {

        return pickupAddress;

    }

    public void setPickupAddress(String pickupAddress) {

        this.pickupAddress = pickupAddress;

    }

    public String getStatus() {

        return status;

    }

    public void setStatus(String status) {

        this.status = status;

    }

    public Long getBikeId() {

        return bikeId;

    }

    public void setBikeId(Long bikeId) {

        this.bikeId = bikeId;

    }

    public String getBikeName() {

        return bikeName;

    }

    public void setBikeName(String bikeName) {

        this.bikeName = bikeName;

    }

}
 