package com.myjournalApp.notificationService.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myjournalApp.notificationService.dto.CreateReminderRequest;
import com.myjournalApp.notificationService.dto.ReminderResponse;
import com.myjournalApp.notificationService.service.ReminderService;

@RestController
@RequestMapping("/reminders")
public class ReminderController {

    private ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping("/create")
    public ResponseEntity<ReminderResponse> createReminder(@RequestBody CreateReminderRequest request) {
        try{
            ReminderResponse resp = reminderService.createReminder(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(resp);
        } catch (Exception e) {
            System.err.println("Error creating reminder: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    

}
