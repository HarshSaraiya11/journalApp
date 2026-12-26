package com.myjournalApp.journalApp.dto;

import java.time.LocalDateTime;

public class ReminderRequest {

    private Long journalEntryId;
    private String message;
    private LocalDateTime remindAt;

    public ReminderRequest(Long journalEntryId, String message, LocalDateTime remindAt) {
        this.journalEntryId = journalEntryId;
        this.message = message;
        this.remindAt = remindAt;
    }

    public Long getJournalEntryId() {
        return journalEntryId;
    }

    public void setJournalEntryId(Long journalEntryId) {
        this.journalEntryId = journalEntryId;
    }

    public LocalDateTime getRemindAt() {
        return remindAt;
    }

    public void setRemindAt(LocalDateTime remindAt) {
        this.remindAt = remindAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }   
}
