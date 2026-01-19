package com.example.bikeservice.dto.response;

import com.example.bikeservice.entity.EstimationStatus;

public class EstimationResponse {

    private Long estimationId;

    private Long serviceRequestId;

    private Double amount;

    private String remarks;

    private EstimationStatus status;

    public EstimationResponse(Long estimationId,

                              Long serviceRequestId,

                              Double amount,

                              String remarks,

                              EstimationStatus status) {

        this.estimationId = estimationId;

        this.serviceRequestId = serviceRequestId;

        this.amount = amount;

        this.remarks = remarks;

        this.status = status;

    }

    // getters only

    public Long getEstimationId() { return estimationId; }

    public Long getServiceRequestId() { return serviceRequestId; }

    public Double getAmount() { return amount; }

    public String getRemarks() { return remarks; }

    public EstimationStatus getStatus() { return status; }

}
 