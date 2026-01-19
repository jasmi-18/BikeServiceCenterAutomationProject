package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PaymentRepository extends JpaRepository<Payment, Long> {
   Optional<Payment> findByServiceRequest_ServiceRequestId(Long serviceRequestId);
}