package com.example.bikeservice.dto.request;

public class ReminderEnableRequest {

    private Long serviceRequestId;

    private String notificationType;

    public Long getServiceRequestId() {

        return serviceRequestId;

    }

    public void setServiceRequestId(Long serviceRequestId) {

        this.serviceRequestId = serviceRequestId;

    }

    public String getNotificationType() {

        return notificationType;

    }

    public void setNotificationType(String notificationType) {

        this.notificationType = notificationType;

    }

}
 