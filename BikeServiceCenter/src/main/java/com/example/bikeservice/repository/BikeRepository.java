package com.example.bikeservice.repository;
import com.example.bikeservice.entity.Bike;
import com.example.bikeservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BikeRepository extends JpaRepository<Bike, Long> {
   List<Bike> findByUser(User user);
   long countByUser(User user);
}