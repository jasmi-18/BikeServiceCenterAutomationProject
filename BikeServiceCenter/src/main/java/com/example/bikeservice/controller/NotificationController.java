package com.example.bikeservice.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.SendNotificationRequest;
import com.example.bikeservice.entity.Notification;
import com.example.bikeservice.entity.User;
import com.example.bikeservice.repository.UserRepository;
import com.example.bikeservice.service.NotificationService;

@RestController

@RequestMapping("/notification")

public class NotificationController {

    private final NotificationService notificationService;

    private final UserRepository userRepository;

    public NotificationController(NotificationService notificationService,

                                  UserRepository userRepository) {

        this.notificationService = notificationService;

        this.userRepository = userRepository;

    }
    @PostMapping("/send")
    public Notification send(
           @RequestBody SendNotificationRequest request
    ) {
       return notificationService.sendNotification(
           request.getUserId(),
           request.getMessage()
       );
    }

    @GetMapping("/my-notifications")

    public List<Notification> myNotifications() {

        Authentication auth =

                SecurityContextHolder.getContext().getAuthentication();

        String email = auth.getName();

        User user = userRepository.findByEmail(email)

                .orElseThrow(() -> new RuntimeException("User not found"));

        return notificationService.getMyNotifications(user);

    }

    @PostMapping("/read/{notificationId}")

    public String markRead(@PathVariable Long notificationId) {

        notificationService.markAsRead(notificationId);

        return "Notification marked as read";

    }

}
 