package com.example.gestion_rdv.repository;

import com.example.gestion_rdv.entity.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
}
