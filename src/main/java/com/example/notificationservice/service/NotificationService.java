package com.example.notificationservice.service;

import com.example.notificationservice.exception.ResourceNotFoundException;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@RefreshScope
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Page<Notification> findByParticipantId(Long participantId, Pageable pageable) {
        return notificationRepository.findByParticipantId(participantId, pageable);
    }

    public Notification findById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notificarea cu id " + id + " nu a fost găsită"));
    }

    public Notification save(Long participantId, String message, Notification.NotificationType type) {
        Notification notification = new Notification();
        notification.setParticipantId(participantId);
        notification.setMessage(message);
        notification.setType(type);
        log.info("Saving notification for participant: {}", participantId);
        return notificationRepository.save(notification);
    }

    public Notification markAsRead(Long id) {
        Notification notification = findById(id);
        notification.setRead(true);
        return notificationRepository.save(notification);
    }

    public void delete(Long id) {
        findById(id);
        log.info("Deleting notification with id: {}", id);
        notificationRepository.deleteById(id);
    }
}