package com.myjournalApp.notificationService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myjournalApp.notificationService.service.ReminderService;

@RestController
@RequestMapping("/reminders")
public class ReminderController {

    private ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createReminder() {
        // Logic to create a reminder
        return ResponseEntity.ok("Reminder created successfully");
    }
    

}
