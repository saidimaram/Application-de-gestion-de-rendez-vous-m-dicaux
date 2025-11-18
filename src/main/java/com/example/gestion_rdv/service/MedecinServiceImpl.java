package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Agenda;
import com.example.gestion_rdv.entity.Medecin;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.repository.AgendaRepository;
import com.example.gestion_rdv.repository.MedecinRepository;
import com.example.gestion_rdv.repository.RendezvousRepository;
import com.example.gestion_rdv.service.Implements.MedecinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedecinServiceImpl implements MedecinService {

    @Autowired
    private MedecinRepository medecinRepository;

    @Autowired
    private AgendaRepository agendaRepository;

    @Autowired
    private RendezvousRepository rendezvousRepository;


    @Override
    public Medecin createMedecin(Medecin medecin) {
       return medecinRepository.save(medecin);
    }
    @Override
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    @Override
    public Medecin getMedecinById(Long id) {
        return medecinRepository.findById(id).get();
    }

    @Override
    public Medecin updateMedecin(Long id, Medecin medecin) {
        Medecin existing = medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médecin introuvable"));

        existing.setNom(medecin.getNom());
        existing.setPrenom(medecin.getPrenom());
        existing.setEmail(medecin.getEmail());
        existing.setMot_de_passe(medecin.getMot_de_passe());
        existing.setSpecialite(medecin.getSpecialite());

        return medecinRepository.save(existing);
    }

    @Override
    public void deleteMedecin(Long id) {
        medecinRepository.deleteById(id);
    }





    @Override
    public Agenda gererAgenda(Long idMedecin, Agenda agenda) {
        Medecin medecin = getMedecinById(idMedecin);
        medecin.setAgenda(agenda);
        agendaRepository.save(agenda);
        return agenda;
    }

    @Override
    public List<Rendezvous> voirRendezvous(Long idMedecin) {
        return rendezvousRepository.findByMedecin_IdUser(idMedecin);
    }

    @Override
    public Rendezvous confirmerRendezvous(Long idRendezvous) {
        Rendezvous r = rendezvousRepository.findById(idRendezvous)
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));
        r.setState(true);
        return rendezvousRepository.save(r);
    }

    @Override
    public Rendezvous annulerRendezvous(Long idRendezvous) {
        Rendezvous r = rendezvousRepository.findById(idRendezvous)
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));
        r.setState(false);
        return rendezvousRepository.save(r);
    }

    @Override
    public Rendezvous modifierRendezvous(Long idRendezvous, Rendezvous newData) {
        Rendezvous r = rendezvousRepository.findById(idRendezvous)
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));

        r.setDate(newData.getDate());
       // r.setPatient(newData.getPatient());
        r.setMedecin(newData.getMedecin());

        return rendezvousRepository.save(r);
    }

    @Override
    public List<Rendezvous> afficherHistoriqueRv(Long idMedecin) {
        return rendezvousRepository.findByMedecin_IdUser(idMedecin);
    }
}
