package com.example.bikeservice.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bikeservice.dto.request.ReminderEnableRequest;
import com.example.bikeservice.entity.Reminder;
import com.example.bikeservice.service.ReminderService;

@RestController

@RequestMapping("/reminder")

public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {

        this.reminderService = reminderService;

    }

    // ✅ ENABLE REMINDER (JSON)

    @PostMapping("/enable")

    public Reminder enable(@RequestBody ReminderEnableRequest request) {

        return reminderService.enableReminder(

                request.getServiceRequestId(),

                request.getNotificationType()

        );

    }

    // ✅ DISABLE REMINDER (PATH VARIABLE IS FINE)

    @PostMapping("/disable/{serviceRequestId}")

    public String disable(@PathVariable Long serviceRequestId) {

        reminderService.disableReminder(serviceRequestId);

        return "Reminder disabled";

    }

}
 