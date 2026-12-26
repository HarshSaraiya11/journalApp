package com.myjournalApp.notificationService.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CreateReminderRequest {

    private Long journalId;
    private String message;
    private LocalDateTime remindAt;
    
}
