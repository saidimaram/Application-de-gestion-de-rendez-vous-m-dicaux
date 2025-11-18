package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Agenda;
import com.example.gestion_rdv.entity.Medecin;
import com.example.gestion_rdv.entity.Rendezvous;

import java.util.List;

public interface MedecinService {
    Medecin createMedecin(Medecin medecin);
    List<Medecin> getAllMedecins();
    Medecin getMedecinById(Long id);
    Medecin updateMedecin(Long id, Medecin medecin);
    void deleteMedecin(Long id);



    Agenda gererAgenda(Long idMedecin, Agenda agenda);
    List<Rendezvous> voirRendezvous(Long idMedecin);
    Rendezvous confirmerRendezvous(Long idRendezvous);
    Rendezvous annulerRendezvous(Long idRendezvous);
    Rendezvous modifierRendezvous(Long idRendezvous, Rendezvous newData);
    List<Rendezvous> afficherHistoriqueRv(Long idMedecin);
}
