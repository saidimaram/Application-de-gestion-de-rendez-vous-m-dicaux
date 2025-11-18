package com.example.gestion_rdv.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
@Table(name = "Agenda")
@NoArgsConstructor
@Data
public class Agenda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private Medecin medecin;

    @OneToMany(mappedBy = "agenda", cascade = CascadeType.ALL)
    private List<Creneau> disponibilites;

    @OneToMany(mappedBy = "agenda", cascade = CascadeType.ALL)
    private List<Rendezvous> rendezVous;

    public Agenda(Long id, Medecin medecin, List<Creneau> disponibilites, List<Rendezvous> rendezVous) {
        this.id = id;
        this.medecin = medecin;
        this.disponibilites = disponibilites;
        this.rendezVous = rendezVous;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public List<Creneau> getDisponibilites() {
        return disponibilites;
    }

    public void setDisponibilites(List<Creneau> disponibilites) {
        this.disponibilites = disponibilites;
    }

    public List<Rendezvous> getRendezVous() {
        return rendezVous;
    }

    public void setRendezVous(List<Rendezvous> rendezVous) {
        this.rendezVous = rendezVous;
    }
}
