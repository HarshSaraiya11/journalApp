package com.myjournalApp.notificationService.service;

import org.springframework.stereotype.Service;

import com.myjournalApp.notificationService.dto.CreateReminderRequest;
import com.myjournalApp.notificationService.dto.ReminderResponse;
import com.myjournalApp.notificationService.entity.Reminder;
import com.myjournalApp.notificationService.repository.ReminderRepository;

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;

    public ReminderService(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    public ReminderResponse createReminder(CreateReminderRequest request) {
            Reminder reminder = new Reminder(request.getJournalId(), request.getMessage(), request.getRemindAt());
            Reminder saved = reminderRepository.save(reminder);
            System.out.println("Reminder created with ID: " + saved.getId() + " and status: " + saved.getStatus());
            return new ReminderResponse(saved.getId(), saved.getStatus().toString());
    }
    
}
