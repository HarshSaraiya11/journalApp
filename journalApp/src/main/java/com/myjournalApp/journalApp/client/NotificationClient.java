package com.myjournalApp.journalApp.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.myjournalApp.journalApp.dto.ReminderRequest;
import com.myjournalApp.journalApp.dto.ReminderResponse;

@Component
public class NotificationClient {

    private final RestClient restClient;

    public NotificationClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public void checkConnection() {
        restClient.post()
                .uri("/reminders/create")
                .retrieve().toBodilessEntity();
    }

    public ReminderResponse createReminder(ReminderRequest reminderRequest) {
            return restClient.post()
                    .uri("/reminders/create")
                    .body(reminderRequest)
                    .retrieve().body(ReminderResponse.class);
    }

}


