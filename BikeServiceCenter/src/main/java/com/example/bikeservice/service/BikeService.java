package com.example.bikeservice.service;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.bikeservice.dto.request.AddBikeRequest;
import com.example.bikeservice.dto.request.UpdateBikeRequest;
import com.example.bikeservice.dto.response.BikeResponse;
import com.example.bikeservice.entity.Bike;
import com.example.bikeservice.entity.User;
import com.example.bikeservice.mapper.BikeMapper;
import com.example.bikeservice.repository.BikeRepository;
import com.example.bikeservice.repository.UserRepository;

import jakarta.transaction.Transactional;
@Service

public class BikeService {

    private final BikeRepository bikeRepository;

    private final UserRepository userRepository;

    public BikeService(BikeRepository bikeRepository,

                       UserRepository userRepository) {

        this.bikeRepository = bikeRepository;

        this.userRepository = userRepository;

    }

    // ✅ ADD IT HERE (inside class, outside other methods)

    private User getLoggedInUser() {

        Authentication authentication =

                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)

                .orElseThrow(() -> new RuntimeException("User not found"));

    }

    
 

    public void addBike(AddBikeRequest request) {

        Bike bike = BikeMapper.toEntity(request);

        bike.setUser(getLoggedInUser());

        bikeRepository.save(bike);

    }

    // ================= GET MY BIKES =================

    public List<BikeResponse> getMyBikes() {

        User user = getLoggedInUser();

        return bikeRepository.findByUser(user)

                .stream()

                .map(BikeMapper::toResponse)

                .toList();

    }

    // ================= GET BIKE BY ID =================

    public BikeResponse getBikeById(Long bikeId) {

        User user = getLoggedInUser();

        Bike bike = bikeRepository.findById(bikeId)

                .orElseThrow(() -> new RuntimeException("Bike not found"));

        if (!bike.getUser().getUserId().equals(user.getUserId())) {

            throw new RuntimeException("Access denied");

        }

        return BikeMapper.toResponse(bike);

    }

    // ================= UPDATE BIKE =================

    @Transactional

    public void updateBike(Long bikeId, UpdateBikeRequest request) {

        User user = getLoggedInUser();

        Bike bike = bikeRepository.findById(bikeId)

                .orElseThrow(() -> new RuntimeException("Bike not found"));

        if (!bike.getUser().getUserId().equals(user.getUserId())) {

            throw new RuntimeException("Access denied");

        }

        bike.setBikeName(request.getBikeName());

        bike.setModel(request.getModel());

        bike.setNumberPlate(request.getNumberPlate());

    }

    // ================= DELETE BIKE =================

    public void deleteBike(Long bikeId) {

        User user = getLoggedInUser();

        Bike bike = bikeRepository.findById(bikeId)

                .orElseThrow(() -> new RuntimeException("Bike not found"));

        if (!bike.getUser().getUserId().equals(user.getUserId())) {

            throw new RuntimeException("Access denied");

        }

        bikeRepository.delete(bike);

    }

    // ================= COUNT MY BIKES =================

    public long countMyBikes() {

        User user = getLoggedInUser();

        return bikeRepository.countByUser(user);

    }

    // ================= HELPER =================

    

}
 