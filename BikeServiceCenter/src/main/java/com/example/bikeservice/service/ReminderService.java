package com.example.bikeservice.service;

import com.example.bikeservice.entity.Reminder;

import com.example.bikeservice.entity.ServiceRequest;

import com.example.bikeservice.repository.ReminderRepository;

import com.example.bikeservice.repository.ServiceRequestRepository;

import org.springframework.stereotype.Service;

@Service

public class ReminderService {

    private final ReminderRepository reminderRepository;

    private final ServiceRequestRepository serviceRequestRepository;

    public ReminderService(ReminderRepository reminderRepository,

                           ServiceRequestRepository serviceRequestRepository) {

        this.reminderRepository = reminderRepository;

        this.serviceRequestRepository = serviceRequestRepository;

    }

    // ============================

    // USER – ENABLE REMINDER

    // ============================

    public Reminder enableReminder(Long serviceRequestId,

                                   String notificationType) {

        ServiceRequest request = serviceRequestRepository.findById(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Service request not found"));

        Reminder reminder = reminderRepository

                .findByServiceRequest_ServiceRequestId(serviceRequestId)

                .orElse(new Reminder());

        reminder.setServiceRequest(request);

        reminder.setNotificationType(notificationType);

        reminder.setEnabled(true);

        return reminderRepository.save(reminder);

    }

    // ============================

    // USER – DISABLE REMINDER

    // ============================

    public void disableReminder(Long serviceRequestId) {

        Reminder reminder = reminderRepository

                .findByServiceRequest_ServiceRequestId(serviceRequestId)

                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        reminder.setEnabled(false);

        reminderRepository.save(reminder);

    }

}
 