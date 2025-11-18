package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Medecin;
import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.entity.enums.EtatRdv;
import com.example.gestion_rdv.exception.BusinessException;
import com.example.gestion_rdv.exception.ResourceNotFoundException;
import com.example.gestion_rdv.exception.UnauthorizedException;
import com.example.gestion_rdv.repository.MedecinRepository;
import com.example.gestion_rdv.repository.PatientRepository;
import com.example.gestion_rdv.repository.RendezvousRepository;
import com.example.gestion_rdv.service.Implements.NotificationService;
import com.example.gestion_rdv.service.Implements.RendezvousService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor

public class RendezvousServiceImp implements RendezvousService {
    private final RendezvousRepository rendezvousRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;
    private final NotificationService notificationService;

    @Override
    public Rendezvous reserverRendezvous(Long patientId, Rendezvous rendezvousData) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));

        Medecin medecin = medecinRepository.findById(rendezvousData.getMedecin().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Médecin non trouvé"));

        // Vérifications
        if (rendezvousData.getDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException("La date doit être dans le futur");
        }

        if (rendezvousRepository.existsByMedecinAndDate(medecin.getId(), rendezvousData.getDate())) {
            throw new BusinessException("Ce créneau est déjà réservé");
        }

        // Créer le rendez-vous
        Rendezvous rendezvous = new Rendezvous();
        rendezvous.setPatient(patient);
        rendezvous.setMedecin(medecin);
        rendezvous.setDate(rendezvousData.getDate());
        rendezvous.setState(EtatRdv.EN_ATTENTE);

        Rendezvous saved = rendezvousRepository.save(rendezvous);

        // Notifier le médecin
        notificationService.creerNotificationNouveauRdv(medecin, saved);

        return saved;
    }

    @Override
    public Rendezvous annulerRendezvous(Long rdvId, Long userId) {
        Rendezvous rdv = rendezvousRepository.findById(rdvId)
                .orElseThrow(() -> new ResourceNotFoundException("Rendez-vous non trouvé"));

        boolean isPatient = rdv.getPatient().getId().equals(userId);
        boolean isMedecin = rdv.getMedecin().getId().equals(userId);

        if (!isPatient && !isMedecin) {
            throw new UnauthorizedException("Non autorisé à annuler ce rendez-vous");
        }

        if (rdv.getState() == EtatRdv.ANNULE) {
            throw new BusinessException("Ce rendez-vous est déjà annulé");
        }

        if (rdv.getState() == EtatRdv.TERMINE) {
            throw new BusinessException("Impossible d'annuler un rendez-vous terminé");
        }

        rdv.setState(EtatRdv.ANNULE);
        Rendezvous updated = rendezvousRepository.save(rdv);

        // Notifier l'autre partie
        if (isPatient) {
            notificationService.creerNotificationAnnulation(rdv.getMedecin(), updated);
        } else {
            notificationService.creerNotificationAnnulation(rdv.getPatient(), updated);
        }

        return updated;
    }

    @Override
    public Rendezvous modifierRendezvous(Long rdvId, Long patientId, Rendezvous modificationData) {
        Rendezvous rdv = rendezvousRepository.findById(rdvId)
                .orElseThrow(() -> new ResourceNotFoundException("Rendez-vous non trouvé"));

        if (!rdv.getPatient().getId().equals(patientId)) {
            throw new UnauthorizedException("Non autorisé à modifier ce rendez-vous");
        }

        if (!rdv.isModifiable()) {
            throw new BusinessException("Ce rendez-vous ne peut plus être modifié");
        }

        // Modifier la date si fournie
        if (modificationData.getDate() != null) {
            if (modificationData.getDate().isBefore(LocalDateTime.now())) {
                throw new BusinessException("La nouvelle date doit être dans le futur");
            }

            if (!modificationData.getDate().equals(rdv.getDate()) &&
                    rendezvousRepository.existsByMedecinAndDate(rdv.getMedecin().getId(), modificationData.getDate())) {
                throw new BusinessException("Le nouveau créneau est déjà réservé");
            }

            rdv.setDate(modificationData.getDate());
            rdv.setState(EtatRdv.EN_ATTENTE);
        }

        Rendezvous updated = rendezvousRepository.save(rdv);

        // Notifier le médecin
        notificationService.creerNotificationModification(rdv.getMedecin(), updated);

        return updated;
    }

    @Override
    public Rendezvous getRendezvous(Long id) {
        return rendezvousRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rendez-vous non trouvé"));
    }
}
