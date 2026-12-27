package com.myjournalApp.notificationService.dto;
import lombok.Data;

@Data
public class ReminderResponse {
    
    private Long id;
    private String status;

    public ReminderResponse(Long id, String status) {
        this.id = id;
        this.status = status;
    }

    // public Long getId() {
    //     return id;
    // }

    // public String getStatus() {
    //     return status;
    // }
}
