package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
   Optional<Delivery> findByServiceRequest_ServiceRequestId(Long serviceRequestId);
}