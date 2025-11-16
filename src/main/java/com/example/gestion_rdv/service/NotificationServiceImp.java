package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.*;
import com.example.gestion_rdv.entity.enums.TypeNotification;
import com.example.gestion_rdv.exception.ResourceNotFoundException;
import com.example.gestion_rdv.repository.NotificationRepository;
import com.example.gestion_rdv.repository.RendezvousRepository;
import com.example.gestion_rdv.service.Implements.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j

public class NotificationServiceImp implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final RendezvousRepository rendezvousRepository;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm");

    @Override
    public void creerNotificationRappel(Utilisateur destinataire, Rendezvous rdv) {
        Notification notification = new Notification();
        notification.setDestinataire(destinataire);
        notification.setPatient(rdv.getPatient());
        notification.setMedecin(rdv.getMedecin());
        notification.setType(TypeNotification.RAPPEL);

        String message = String.format(
                "Rappel : Rendez-vous demain le %s avec %s",
                rdv.getDate().format(formatter),
                destinataire instanceof Patient ?
                        "Dr. " + rdv.getMedecin().getNom() :
                        rdv.getPatient().getNomComplet()
        );

        notification.setMessage(message);
        notificationRepository.save(notification);

        log.info("Notification rappel créée pour {}", destinataire.getEmail());
    }

    @Override
    public void creerNotificationAnnulation(Utilisateur destinataire, Rendezvous rdv) {
        Notification notification = new Notification();
        notification.setDestinataire(destinataire);
        notification.setPatient(rdv.getPatient());
        notification.setMedecin(rdv.getMedecin());
        notification.setType(TypeNotification.ANNULATION);
        notification.setMessage("Rendez-vous du " + rdv.getDate().format(formatter) + " annulé");

        notificationRepository.save(notification);
        log.info("Notification annulation créée pour {}", destinataire.getEmail());
    }

    @Override
    public void creerNotificationNouveauRdv(Medecin medecin, Rendezvous rdv) {
        Notification notification = new Notification();
        notification.setDestinataire(medecin);
        notification.setPatient(rdv.getPatient());
        notification.setMedecin(medecin);
        notification.setType(TypeNotification.NOUVEAU_RDV);
        notification.setMessage(String.format(
                "Nouvelle demande de rendez-vous de %s pour le %s",
                rdv.getPatient().getNomComplet(),
                rdv.getDate().format(formatter)
        ));

        notificationRepository.save(notification);
        log.info("Notification nouveau RDV créée pour Dr. {}", medecin.getNom());
    }

    @Override
    public void creerNotificationConfirmation(Patient patient, Rendezvous rdv) {
        Notification notification = new Notification();
        notification.setDestinataire(patient);
        notification.setPatient(patient);
        notification.setMedecin(rdv.getMedecin());
        notification.setType(TypeNotification.CONFIRMATION);
        notification.setMessage(String.format(
                "Rendez-vous confirmé avec Dr. %s le %s",
                rdv.getMedecin().getNom(),
                rdv.getDate().format(formatter)
        ));

        notificationRepository.save(notification);
        log.info("Notification confirmation créée pour {}", patient.getEmail());
    }

    @Override
    public void creerNotificationModification(Utilisateur destinataire, Rendezvous rdv) {
        Notification notification = new Notification();
        notification.setDestinataire(destinataire);
        notification.setPatient(rdv.getPatient());
        notification.setMedecin(rdv.getMedecin());
        notification.setType(TypeNotification.MODIFICATION);
        notification.setMessage("Rendez-vous modifié : nouvelle date le " + rdv.getDate().format(formatter));

        notificationRepository.save(notification);
        log.info("Notification modification créée pour {}", destinataire.getEmail());
    }

    @Override
    public List<Notification> getNotifications(Long userId) {
        return notificationRepository.findByDestinataireIdOrderByCreatedAtDesc(userId);
    }

    @Override
    public List<Notification> getNotificationsNonLues(Long userId) {
        return notificationRepository.findNonLuesByUserId(userId);
    }

    @Override
    public void marquerCommeLue(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification non trouvée"));

        notification.setLue(true);
        notificationRepository.save(notification);
    }

    @Override
    public void marquerToutesCommeLues(Long userId) {
        List<Notification> notifications = notificationRepository.findNonLuesByUserId(userId);
        notifications.forEach(notif -> notif.setLue(true));
        notificationRepository.saveAll(notifications);
    }

    @Override
    public long countNonLues(Long userId) {
        return notificationRepository.countByDestinataireIdAndLueFalse(userId);
    }

    @Override
    public void supprimerNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

    @Override
    @Scheduled(cron = "0 0 9 * * ?")
    public void envoyerRappelsAutomatiques() {
        log.info("Début envoi rappels automatiques");

        LocalDateTime demain = LocalDateTime.now().plusDays(1).withHour(0).withMinute(0).withSecond(0);
        LocalDateTime apreDemain = demain.plusDays(1);

        List<Rendezvous> rendezvousDemain = rendezvousRepository.findRendezvousDemain(demain, apreDemain);

        log.info("{} rendez-vous trouvés pour demain", rendezvousDemain.size());

        rendezvousDemain.forEach(rdv -> {
            creerNotificationRappel(rdv.getPatient(), rdv);
            creerNotificationRappel(rdv.getMedecin(), rdv);
        });

        log.info("Fin envoi rappels automatiques");
    }
}
