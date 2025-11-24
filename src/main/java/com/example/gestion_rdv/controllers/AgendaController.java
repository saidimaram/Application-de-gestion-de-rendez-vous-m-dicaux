package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Agenda;
import com.example.gestion_rdv.entity.Creneau;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.service.Implements.AgendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendas")
@CrossOrigin("*")
public class AgendaController {

    @Autowired
    private AgendaService agendaService;

    // CRUD
    @PostMapping("/create")
    public Agenda create(@RequestBody Agenda a) {
        return agendaService.createAgenda(a);
    }

    @GetMapping("/getAll")
    public List<Agenda> getAll() {
        return agendaService.getAllAgendas();
    }

    @GetMapping("/{id}")
    public Agenda getById(@PathVariable Long id) {
        return agendaService.getAgendaById(id);
    }

    @PutMapping("/{id}")
    public Agenda update(@PathVariable Long id, @RequestBody Agenda a) {
        a.setId(id);
        return agendaService.updateAgenda(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        agendaService.deleteAgenda(id);
    }

    // ACTIONS AVANCÉES

    @PostMapping("/{idAgenda}/creneaux")
    public Agenda ajouterCreneau(@PathVariable Long idAgenda, @RequestBody Creneau c) {
        return agendaService.ajouterCreneau(idAgenda, c);
    }

    @DeleteMapping("/{idAgenda}/creneaux/{idCreneau}")
    public Agenda supprimerCreneau(@PathVariable Long idAgenda, @PathVariable Long idCreneau) {
        return agendaService.supprimerCreneau(idAgenda, idCreneau);
    }

    @PutMapping("/{idAgenda}/rdv/{idRdv}/annuler")
    public Rendezvous annuler(@PathVariable Long idAgenda, @PathVariable Long idRdv) {
        return agendaService.annulerRendezvous(idAgenda, idRdv);
    }

    @PutMapping("/{idAgenda}/rdv/modifier")
    public Rendezvous modifier(@PathVariable Long idAgenda, @RequestBody Rendezvous r) {
        return agendaService.modifierRendezvous(idAgenda, r);
    }
}
