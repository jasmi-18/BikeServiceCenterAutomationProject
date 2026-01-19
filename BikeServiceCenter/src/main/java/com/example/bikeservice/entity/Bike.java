package com.example.bikeservice.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "bike")
public class Bike {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long bikeId;
   @Column(nullable = false)
   private String bikeName;
   @Column(nullable = false)
   private String model;
   @Column(nullable = false, unique = true)
   private String numberPlate;
   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "user_id", nullable = false)
   private User user;
   // getters and setters
   public Long getBikeId() {
       return bikeId;
   }
   public void setBikeId(Long bikeId) {
       this.bikeId = bikeId;
   }
   public String getBikeName() {
       return bikeName;
   }
   public void setBikeName(String bikeName) {
       this.bikeName = bikeName;
   }
   public String getModel() {
       return model;
   }
   public void setModel(String model) {
       this.model = model;
   }
   public String getNumberPlate() {
       return numberPlate;
   }
   public void setNumberPlate(String numberPlate) {
       this.numberPlate = numberPlate;
   }
   public User getUser() {
       return user;
   }
   public void setUser(User user) {
       this.user = user;
   }
}