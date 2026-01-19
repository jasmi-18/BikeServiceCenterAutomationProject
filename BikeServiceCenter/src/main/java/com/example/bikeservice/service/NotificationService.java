package com.example.bikeservice.service;

import com.example.bikeservice.entity.Notification;

import com.example.bikeservice.entity.User;

import com.example.bikeservice.repository.NotificationRepository;

import com.example.bikeservice.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class NotificationService {

    private final NotificationRepository notificationRepository;

    private final UserRepository userRepository;

    public NotificationService(NotificationRepository notificationRepository,

                               UserRepository userRepository) {

        this.notificationRepository = notificationRepository;

        this.userRepository = userRepository;

    }

    // ============================

    // ADMIN – SEND NOTIFICATION

    // ============================

    public Notification sendNotification(Long userId, String message) {

        User user = userRepository.findById(userId)

                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = new Notification();

        notification.setUser(user);

        notification.setMessage(message);

        notification.setReadStatus(false);

        return notificationRepository.save(notification);

    }

    // ============================

    // USER – VIEW MY NOTIFICATIONS

    // ============================

    public List<Notification> getMyNotifications(User user) {

        return notificationRepository.findByUser(user);

    }

    // ============================

    // USER – MARK AS READ

    // ============================

    public void markAsRead(Long notificationId) {

        Notification notification = notificationRepository.findById(notificationId)

                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setReadStatus(true);

        notificationRepository.save(notification);

    }

}
 