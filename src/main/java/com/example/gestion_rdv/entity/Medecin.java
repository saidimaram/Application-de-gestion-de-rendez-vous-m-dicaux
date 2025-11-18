package com.example.gestion_rdv.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "Medecin")
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
public class Medecin extends User {
    @ManyToOne(cascade = CascadeType.ALL)
    private Specialite specialite;

    @Column(name = "specialite_nom")
    private String specialiteNom;

    @OneToOne(mappedBy = "medecin", cascade = CascadeType.ALL)
    private Agenda agenda;

    @OneToMany(mappedBy = "medecin", cascade = CascadeType.ALL)
    private List<Rendezvous> rendezVous;

    public Medecin(Long id_user, String nom, String prenom, String date_naissance, String email, String mot_de_passe, String role, Specialite specialite, Agenda agenda, List<Rendezvous> rendezVous) {
        super(id_user, nom, prenom, date_naissance, email, mot_de_passe, role);
        this.specialite = specialite;
        this.agenda = agenda;
        this.rendezVous = rendezVous;
    }

    public Medecin(Specialite specialite, Agenda agenda, List<Rendezvous> rendezVous) {
        this.specialite = specialite;
        this.agenda = agenda;
        this.rendezVous = rendezVous;
    }

    public Specialite getSpecialite() {
        return specialite;
    }

    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }

    public Agenda getAgenda() {
        return agenda;
    }

    public void setAgenda(Agenda agenda) {
        this.agenda = agenda;
    }

    public List<Rendezvous> getRendezVous() {
        return rendezVous;
    }

    public void setRendezVous(List<Rendezvous> rendezVous) {
        this.rendezVous = rendezVous;
    }
}
