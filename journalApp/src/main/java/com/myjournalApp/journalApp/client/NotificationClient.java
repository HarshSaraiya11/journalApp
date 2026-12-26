package com.myjournalApp.journalApp.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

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
    }


