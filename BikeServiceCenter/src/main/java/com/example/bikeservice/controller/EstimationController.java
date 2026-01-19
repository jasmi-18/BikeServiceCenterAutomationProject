package com.example.bikeservice.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.EstimationCreateRequest;
import com.example.bikeservice.dto.request.EstimationUpdateRequest;
import com.example.bikeservice.dto.response.EstimationResponse;
import com.example.bikeservice.entity.Estimation;
import com.example.bikeservice.service.EstimationService;



@RestController

@RequestMapping("/estimation")

public class EstimationController {

    private final EstimationService estimationService;

    public EstimationController(EstimationService estimationService) {

        this.estimationService = estimationService;

    }

    // CREATE

    @PostMapping("/create")

    public EstimationResponse create(@RequestBody EstimationCreateRequest request) {

        Estimation estimation = estimationService.createEstimation(

                request.getServiceRequestId(),

                request.getAmount(),

                request.getRemarks()

        );

        return new EstimationResponse(

                estimation.getEstimationId(),

                estimation.getServiceRequest().getServiceRequestId(),

                estimation.getAmount(),

                estimation.getRemarks(),

                estimation.getStatus()

        );

    }

    // VIEW

    @GetMapping("/{serviceRequestId}")

    public Estimation view(@PathVariable Long serviceRequestId) {

        return estimationService.viewEstimation(serviceRequestId);

    }

    // APPROVE

    @PostMapping("/approve")

    public String approve(@RequestBody Map<String, Long> body) {

        estimationService.approveEstimation(body.get("serviceRequestId"));

        return "Estimation approved";

    }

    // REJECT

    @PostMapping("/reject")

    public String reject(@RequestBody Map<String, Long> body) {

        estimationService.rejectEstimation(body.get("serviceRequestId"));

        return "Estimation rejected";

    }

    // UPDATE

    @PutMapping("/update/{estimationId}")

    public String update(

            @PathVariable Long estimationId,

            @RequestBody EstimationUpdateRequest request

    ) {

        estimationService.updateEstimation(estimationId, request.getAmount());

        return "Estimation updated";

    }

}
 