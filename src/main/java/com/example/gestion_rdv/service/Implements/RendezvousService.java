package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Rendezvous;

public interface RendezvousService {

    Rendezvous reserverRendezvous(Long patientId, Rendezvous rendezvousData);

    Rendezvous annulerRendezvous(Long rdvId, Long userId);

    Rendezvous modifierRendezvous(Long rdvId, Long patientId, Rendezvous modificationData);

    Rendezvous getRendezvous(Long id);
}