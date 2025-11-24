package com.example.gestion_rdv.repository;

import com.example.gestion_rdv.entity.Rendezvous;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RendezvousRepository extends JpaRepository<Rendezvous, Long> {
    List<Rendezvous> findByMedecin_IdUser(Long idUser);

}
