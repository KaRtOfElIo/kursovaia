package pro.sky.telegrambot.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pro.sky.telegrambot.entity.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationTaskService {

    private final NotificationTaskRepository notificationTaskRepository;

    public NotificationTaskService(NotificationTaskRepository notificationTaskRepository) {
        this.notificationTaskRepository = notificationTaskRepository;
    }

    public void save(NotificationTask task) {
        notificationTaskRepository.save(task);
    }

    public List<NotificationTask> getTasksToSend(LocalDateTime dateTime) {
        return notificationTaskRepository.findByNotificationDateTime(dateTime);
    }

    @Transactional
    public void delete(NotificationTask task) {
        notificationTaskRepository.delete(task);
    }
}