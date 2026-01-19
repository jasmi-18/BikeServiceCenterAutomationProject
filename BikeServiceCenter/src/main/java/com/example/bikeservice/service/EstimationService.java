package com.example.bikeservice.service;

import com.example.bikeservice.entity.*;

import com.example.bikeservice.repository.*;

import org.springframework.stereotype.Service;



@Service

public class EstimationService {

    private final EstimationRepository estimationRepository;

    private final ServiceRequestRepository serviceRequestRepository;

    public EstimationService(EstimationRepository estimationRepository,

                             ServiceRequestRepository serviceRequestRepository) {

        this.estimationRepository = estimationRepository;

        this.serviceRequestRepository = serviceRequestRepository;

    }

    // ============================

    // CREATE ESTIMATION (ADMIN)

    // ============================

    public Estimation createEstimation(Long serviceRequestId, Double amount, String remarks) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        // prevent duplicate estimation

        estimationRepository.findByServiceRequest_ServiceRequestId(serviceRequestId)

                .ifPresent(e -> {

                    throw new RuntimeException("Estimation already exists");

                });

        Estimation estimation = new Estimation();

        estimation.setServiceRequest(request);

        estimation.setAmount(amount);

        estimation.setRemarks(remarks);

        estimation.setStatus(EstimationStatus.PENDING);

        return estimationRepository.save(estimation);

    }

    // ============================

    // VIEW ESTIMATION (USER)

    // ============================

    public Estimation viewEstimation(Long serviceRequestId) {

        return estimationRepository

                .findByServiceRequest_ServiceRequestId(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Estimation not found"));

    }

    // ============================

    // APPROVE ESTIMATION (USER)

    // ============================

    public void approveEstimation(Long serviceRequestId) {

        Estimation estimation = viewEstimation(serviceRequestId);

        estimation.setStatus(EstimationStatus.APPROVED);

        estimationRepository.save(estimation);

    }

    // ============================

    // REJECT ESTIMATION (USER)

    // ============================

    public void rejectEstimation(Long serviceRequestId) {

        Estimation estimation = viewEstimation(serviceRequestId);

        estimation.setStatus(EstimationStatus.REJECTED);

        estimationRepository.save(estimation);

    }

    // ============================

    // UPDATE ESTIMATION (ADMIN)

    // ============================

    public void updateEstimation(Long estimationId, Double amount) {

        Estimation estimation = estimationRepository.findById(estimationId)

                .orElseThrow(() -> new RuntimeException("Estimation not found"));

        estimation.setAmount(amount);

        estimationRepository.save(estimation);

    }

}
 