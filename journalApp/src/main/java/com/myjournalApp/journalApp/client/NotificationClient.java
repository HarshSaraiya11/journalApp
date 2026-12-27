package com.myjournalApp.journalApp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.myjournalApp.journalApp.dto.ReminderRequest;
import com.myjournalApp.journalApp.dto.ReminderResponse;

@FeignClient(name = "notification-service", url = "http://localhost:8081")
public interface NotificationClient {

    @PostMapping("/reminders/create")
    ReminderResponse createReminder(@RequestBody ReminderRequest reminderRequest);

    /* Commented for Spring Cloud OpenFeign implementation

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
                    
    */

}


