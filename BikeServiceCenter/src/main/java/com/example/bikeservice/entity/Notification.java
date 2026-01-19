package com.example.bikeservice.entity;

import jakarta.persistence.*;

@Entity

public class Notification {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long notificationId;

    private String message;

    private boolean readStatus;

    @ManyToOne

    @JoinColumn(name = "user_id")

    private User user;

    // ===== getters & setters =====

    public Long getNotificationId() {

        return notificationId;

    }

    public void setNotificationId(Long notificationId) {

        this.notificationId = notificationId;

    }

    public String getMessage() {

        return message;

    }

    public void setMessage(String message) {

        this.message = message;

    }

    public boolean isReadStatus() {

        return readStatus;

    }

    public void setReadStatus(boolean readStatus) {

        this.readStatus = readStatus;

    }

    public User getUser() {

        return user;

    }

    public void setUser(User user) {

        this.user = user;

    }

}
 