package com.example.gestion_rdv.repository;

import com.example.gestion_rdv.entity.Agenda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendaRepository extends JpaRepository<Agenda, Long> {
}
