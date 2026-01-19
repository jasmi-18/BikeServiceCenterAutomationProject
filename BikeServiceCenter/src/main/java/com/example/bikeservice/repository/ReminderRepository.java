package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ReminderRepository extends JpaRepository<Reminder, Long> {
   Optional<Reminder> findByServiceRequest_ServiceRequestId(Long serviceRequestId);
}