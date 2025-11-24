package com.example.gestion_rdv.repository;

import com.example.gestion_rdv.entity.Creneau;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreneauRepository extends JpaRepository<Creneau, Long> {
}
