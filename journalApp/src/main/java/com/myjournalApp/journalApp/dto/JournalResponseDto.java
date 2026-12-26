package com.myjournalApp.journalApp.dto;

import lombok.Data;


@Data
public class JournalResponseDto {
    private String title;
    private String content;
    private ReminderResponse reminderResponse;
    
    public JournalResponseDto(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public JournalResponseDto(String title, String content, ReminderResponse reminderResponse) {
        this.title = title;
        this.content = content;
        this.reminderResponse = reminderResponse;
    }
}
