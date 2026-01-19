package com.example.bikeservice.entity;

import jakarta.persistence.*;

@Entity

public class Reminder {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long reminderId;

    private boolean enabled;

    private String notificationType; // MESSAGE, CALL, EMAIL (logical)

    @OneToOne

    @JoinColumn(name = "service_request_id")

    private ServiceRequest serviceRequest;

    // ===== getters & setters =====

    public Long getReminderId() {

        return reminderId;

    }

    public void setReminderId(Long reminderId) {

        this.reminderId = reminderId;

    }

    public boolean isEnabled() {

        return enabled;

    }

    public void setEnabled(boolean enabled) {

        this.enabled = enabled;

    }

    public String getNotificationType() {

        return notificationType;

    }

    public void setNotificationType(String notificationType) {

        this.notificationType = notificationType;

    }

    public ServiceRequest getServiceRequest() {

        return serviceRequest;

    }

    public void setServiceRequest(ServiceRequest serviceRequest) {

        this.serviceRequest = serviceRequest;

    }

}
 