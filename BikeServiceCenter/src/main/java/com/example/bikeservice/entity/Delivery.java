package com.example.bikeservice.entity;

import jakarta.persistence.*;

@Entity

public class Delivery {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long deliveryId;

    private String agentName;

    private String deliveryAddress;

    private String otp;

    private String status;

    @OneToOne

    @JoinColumn(name = "service_request_id")

    private ServiceRequest serviceRequest;

	public Long getDeliveryId() {
		return deliveryId;
	}

	public void setDeliveryId(Long deliveryId) {
		this.deliveryId = deliveryId;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ServiceRequest getServiceRequest() {
		return serviceRequest;
	}

	public void setServiceRequest(ServiceRequest serviceRequest) {
		this.serviceRequest = serviceRequest;
	}

    // getters and setters
    

}
 