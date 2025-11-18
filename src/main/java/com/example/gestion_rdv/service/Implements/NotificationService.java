package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.*;

import java.util.List;

public interface NotificationService {

    void creerNotificationRappel(Utilisateur destinataire, Rendezvous rdv);

    void creerNotificationAnnulation(Utilisateur destinataire, Rendezvous rdv);

    void creerNotificationNouveauRdv(Medecin medecin, Rendezvous rdv);

    void creerNotificationConfirmation(Patient patient, Rendezvous rdv);

    void creerNotificationModification(Utilisateur destinataire, Rendezvous rdv);

    List<Notification> getNotifications(Long userId);

    List<Notification> getNotificationsNonLues(Long userId);

    void marquerCommeLue(Long notificationId);

    void marquerToutesCommeLues(Long userId);

    long countNonLues(Long userId);

    void supprimerNotification(Long notificationId);

    void envoyerRappelsAutomatiques();
}