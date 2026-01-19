package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Notification;
import com.example.bikeservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<Notification, Long> {
   List<Notification> findByUser(User user);
}