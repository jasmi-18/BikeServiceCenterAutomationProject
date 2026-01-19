package com.example.bikeservice.controller;
import com.example.bikeservice.dto.request.AddBikeRequest;
import com.example.bikeservice.dto.request.UpdateBikeRequest;
import com.example.bikeservice.dto.response.BikeResponse;
import com.example.bikeservice.service.BikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/bike")
public class BikeController {
   private final BikeService bikeService;
   // ✅ Explicit constructor (NO Lombok)
   public BikeController(BikeService bikeService) {
       this.bikeService = bikeService;
   }
   // ================= ADD BIKE =================
   @PostMapping("/add")
   public ResponseEntity<String> addBike(@RequestBody AddBikeRequest request) {
       bikeService.addBike(request);
       return ResponseEntity.ok("Bike added successfully");
   }
   // ================= GET MY BIKES =================
   @GetMapping("/my-bikes")
   public ResponseEntity<List<BikeResponse>> getMyBikes() {
       return ResponseEntity.ok(bikeService.getMyBikes());
   }
   // ================= GET BIKE BY ID =================
   @GetMapping("/{bikeId}")
   public ResponseEntity<BikeResponse> getBikeById(@PathVariable Long bikeId) {
       return ResponseEntity.ok(bikeService.getBikeById(bikeId));
   }
   // ================= UPDATE BIKE =================
   @PutMapping("/update/{bikeId}")
   public ResponseEntity<String> updateBike(
           @PathVariable Long bikeId,
           @RequestBody UpdateBikeRequest request
   ) {
       bikeService.updateBike(bikeId, request);
       return ResponseEntity.ok("Bike updated successfully");
   }
   // ================= DELETE BIKE =================
   @DeleteMapping("/{bikeId}")
   public ResponseEntity<String> deleteBike(@PathVariable Long bikeId) {
       bikeService.deleteBike(bikeId);
       return ResponseEntity.ok("Bike deleted successfully");
   }
   // ================= COUNT MY BIKES =================
   @GetMapping("/count")
   public ResponseEntity<Long> countMyBikes() {
       return ResponseEntity.ok(bikeService.countMyBikes());
   }
}