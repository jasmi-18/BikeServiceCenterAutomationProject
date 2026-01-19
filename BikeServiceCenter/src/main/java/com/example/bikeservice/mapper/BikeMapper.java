package com.example.bikeservice.mapper;
import com.example.bikeservice.dto.request.AddBikeRequest;
import com.example.bikeservice.dto.response.BikeResponse;
import com.example.bikeservice.entity.Bike;
public class BikeMapper {
   public static Bike toEntity(AddBikeRequest request) {
       Bike bike = new Bike();
       bike.setBikeName(request.getBikeName());
       bike.setModel(request.getModel());
       bike.setNumberPlate(request.getNumberPlate());
       return bike;
   }
   public static BikeResponse toResponse(Bike bike) {
       BikeResponse response = new BikeResponse();
       response.setBikeId(bike.getBikeId());
       response.setBikeName(bike.getBikeName());
       response.setModel(bike.getModel());
       return response;
   }
}