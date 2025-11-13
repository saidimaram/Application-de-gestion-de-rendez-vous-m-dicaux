package com.example.gestion_rdv.repository;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.entity.enums.EtatRdv;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RendezvousRepository extends JpaRepository<Rendezvous, Long> {

    List<Rendezvous> findByPatientId(Long patientId);

    List<Rendezvous> findByMedecinId(Long medecinId);

    List<Rendezvous> findByPatientIdAndState(Long patientId, EtatRdv state);

    List<Rendezvous> findByMedecinIdAndState(Long medecinId, EtatRdv state);

    @Query("SELECT r FROM Rendezvous r WHERE r.medecin.id = :medecinId " +
            "AND r.date BETWEEN :debut AND :fin AND r.state != 'ANNULE'")
    List<Rendezvous> findByMedecinAndDateBetween(
            @Param("medecinId") Long medecinId,
            @Param("debut") LocalDateTime debut,
            @Param("fin") LocalDateTime fin
    );

    @Query("SELECT r FROM Rendezvous r WHERE r.date >= :demain " +
            "AND r.date < :apreDemain AND r.state = 'CONFIRME'")
    List<Rendezvous> findRendezvousDemain(
            @Param("demain") LocalDateTime demain,
            @Param("apreDemain") LocalDateTime apreDemain
    );

    // Vérifier si un créneau est déjà pris
    @Query("SELECT COUNT(r) > 0 FROM Rendezvous r WHERE r.medecin.id = :medecinId " +
            "AND r.date = :date AND r.state != 'ANNULE'")
    boolean existsByMedecinAndDate(
            @Param("medecinId") Long medecinId,
            @Param("date") LocalDateTime date
    );

    // Statistiques
    @Query("SELECT COUNT(r) FROM Rendezvous r WHERE r.patient.id = :patientId AND r.state = 'TERMINE'")
    long countRendezvousTerminesByPatient(@Param("patientId") Long patientId);
}
