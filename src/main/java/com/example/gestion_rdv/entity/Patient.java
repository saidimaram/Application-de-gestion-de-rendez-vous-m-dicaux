package com.example.gestion_rdv.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "patients")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Patient extends Utilisateur {

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Rendezvous> rendezvous = new ArrayList<>();

    public List<Rendezvous> getHistorique() {
        return rendezvous.stream()
                .filter(rdv -> rdv.getDate().isBefore(LocalDateTime.now()))
                .filter(rdv -> rdv.getState() == com.example.gestion_rdv.entity.enums.EtatRdv.TERMINE)
                .sorted(Comparator.comparing(Rendezvous::getDate).reversed())
                .collect(Collectors.toList());
    }

    public List<Rendezvous> getRendezvousAVenir() {
        return rendezvous.stream()
                .filter(rdv -> rdv.getDate().isAfter(LocalDateTime.now()))
                .filter(rdv -> rdv.getState() != com.example.gestion_rdv.entity.enums.EtatRdv.ANNULE)
                .sorted(Comparator.comparing(Rendezvous::getDate))
                .collect(Collectors.toList());
    }

    public List<Rendezvous> getRendezvousEnAttente() {
        return rendezvous.stream()
                .filter(rdv -> rdv.getState() == com.example.gestion_rdv.entity.enums.EtatRdv.EN_ATTENTE)
                .sorted(Comparator.comparing(Rendezvous::getDate))
                .collect(Collectors.toList());
    }
}