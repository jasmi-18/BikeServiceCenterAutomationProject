package com.example.bikeservice.entity;



import jakarta.persistence.*;

@Entity

public class Estimation {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long estimationId;

    @OneToOne

    @JoinColumn(name = "service_request_id",nullable=false,unique=true)

    private ServiceRequest serviceRequest;

    private Double amount;

    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)

    private EstimationStatus status;

	public Long getEstimationId() {
		return estimationId;
	}

	public void setEstimationId(Long estimationId) {
		this.estimationId = estimationId;
	}

	public ServiceRequest getServiceRequest() {
		return serviceRequest;
	}

	public void setServiceRequest(ServiceRequest serviceRequest) {
		this.serviceRequest = serviceRequest;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public EstimationStatus getStatus() {
		return status;
	}

	public void setStatus(EstimationStatus status) {
		this.status = status;
	}

    // getters and setters
    

}
 