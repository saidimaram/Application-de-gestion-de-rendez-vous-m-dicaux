package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Agenda;
import com.example.gestion_rdv.entity.Creneau;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.repository.AgendaRepository;
import com.example.gestion_rdv.repository.CreneauRepository;
import com.example.gestion_rdv.repository.RendezvousRepository;
import com.example.gestion_rdv.service.Implements.AgendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaServiceImpl implements AgendaService {

    @Autowired
    AgendaRepository agendaRepository;

    @Autowired
    private CreneauRepository creneauRepository;

    @Autowired
    private RendezvousRepository rendezvousRepository;





    @Override
    public Agenda createAgenda(Agenda agenda) {
        return agendaRepository.save(agenda);
    }

    @Override
    public List<Agenda> getAllAgendas() {
        return agendaRepository.findAll();
    }

    @Override
    public Agenda getAgendaById(Long id) {
        return agendaRepository.findById(id).get();
    }

    @Override
    public Agenda updateAgenda(Agenda agenda) {
        return agendaRepository.saveAndFlush(agenda);
    }

    @Override
    public void deleteAgenda(Long id) {
        agendaRepository.deleteById(id);
    }







    @Override
    public Agenda afficherAgenda(Long idAgenda) {
        return getAgendaById(idAgenda);
    }


    @Override
    public Agenda ajouterCreneau(Long idAgenda, Creneau creneau) {
        Agenda agenda = getAgendaById(idAgenda);

        creneau.setAgenda(agenda);
        creneauRepository.save(creneau);

        agenda.getDisponibilites().add(creneau);
        return agendaRepository.save(agenda);
    }


    @Override
    public Agenda supprimerCreneau(Long idAgenda, Long idCreneau) {
        Agenda agenda = getAgendaById(idAgenda);

        Creneau creneau = creneauRepository.findById(idCreneau)
                .orElseThrow(() -> new RuntimeException("Créneau introuvable"));

        agenda.getDisponibilites().remove(creneau);
        creneauRepository.delete(creneau);

        return agendaRepository.save(agenda);
    }


    @Override
    public Rendezvous annulerRendezvous(Long idAgenda, Long idRdv) {
        Rendezvous rdv = rendezvousRepository.findById(idRdv)
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));

        rdv.setState(false); // ou EtatRdv.ANNULE si tu utilises un enum
        return rendezvousRepository.save(rdv);
    }


    @Override
    public Rendezvous modifierRendezvous(Long idAgenda, Rendezvous rdvModifie) {
        Rendezvous rdv = rendezvousRepository.findById(rdvModifie.getId())
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));

        rdv.setDate(rdvModifie.getDate());
        rdv.setState(rdvModifie.getState());

        return rendezvousRepository.save(rdv);
    }
}
