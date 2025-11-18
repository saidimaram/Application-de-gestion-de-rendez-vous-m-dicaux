package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Agenda;
import com.example.gestion_rdv.entity.Creneau;
import com.example.gestion_rdv.entity.Rendezvous;


import java.util.List;

public interface AgendaService {
    Agenda createAgenda(Agenda agenda);
    List<Agenda> getAllAgendas();
    Agenda getAgendaById(Long id);
    Agenda updateAgenda(Agenda agenda);
    void deleteAgenda(Long id);




    Agenda afficherAgenda(Long idAgenda);

    Agenda ajouterCreneau(Long idAgenda, Creneau creneau);

    Agenda supprimerCreneau(Long idAgenda, Long idCreneau);

    Rendezvous annulerRendezvous(Long idAgenda, Long idRendezvous);

    Rendezvous modifierRendezvous(Long idAgenda, Rendezvous rdvModifie);
}
