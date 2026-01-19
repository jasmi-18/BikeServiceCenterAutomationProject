package com.example.bikeservice.repository;
import com.example.bikeservice.entity.ServiceRequest;
import com.example.bikeservice.entity.ServiceStatus;
import com.example.bikeservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
   /* ================= MODULE 3: VIEW SERVICES BY USER ================= */
   List<ServiceRequest> findByUser(User user);
   /* ================= ACTIVE SERVICES ================= */
   List<ServiceRequest> findByStatus(ServiceStatus status);
   /* ================= MULTIPLE ACTIVE STATUSES ================= */
   List<ServiceRequest> findByStatusIn(List<ServiceStatus> statuses);
   /* ================= LIVE TRACKING / DASHBOARD ================= */
   @Query("SELECT s.status, COUNT(s) FROM ServiceRequest s GROUP BY s.status")
   List<Object[]> countByStatus();
}