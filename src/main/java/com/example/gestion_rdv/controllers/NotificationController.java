package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Notification;
import com.example.gestion_rdv.service.NotificationServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationServiceImp notificationService;

    /**
     * Toutes les notifications
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> getNotifications(@PathVariable Long userId) {
        List<Notification> notifications = notificationService.getNotifications(userId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * Notifications non lues
     */
    @GetMapping("/user/{userId}/non-lues")
    public ResponseEntity<List<Notification>> getNotificationsNonLues(@PathVariable Long userId) {
        List<Notification> notifications = notificationService.getNotificationsNonLues(userId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * Compter non lues
     */
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countNonLues(@PathVariable Long userId) {
        long count = notificationService.countNonLues(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * Marquer comme lue
     */
    @PutMapping("/{id}/lue")
    public ResponseEntity<Void> marquerCommeLue(@PathVariable Long id) {
        notificationService.marquerCommeLue(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Marquer toutes comme lues
     */
    @PutMapping("/user/{userId}/marquer-toutes-lues")
    public ResponseEntity<Void> marquerToutesCommeLues(@PathVariable Long userId) {
        notificationService.marquerToutesCommeLues(userId);
        return ResponseEntity.ok().build();
    }

    /**
     * Supprimer notification
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        notificationService.supprimerNotification(id);
        return ResponseEntity.noContent().build();
    }
}