package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Estimation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface EstimationRepository extends JpaRepository<Estimation, Long> {
   Optional<Estimation> findByServiceRequest_ServiceRequestId(Long serviceRequestId);
}