package com.myjournalApp.notificationService.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myjournalApp.notificationService.entity.Reminder;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

}
