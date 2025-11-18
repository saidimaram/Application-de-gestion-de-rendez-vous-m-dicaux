package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.service.RendezvousServiceImp;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rendezvous")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class RendezvousController {

    private final RendezvousServiceImp rendezvousService;

    /**
     * Réserver un rendez-vous
     */
    @PostMapping("/reserver")
    public ResponseEntity<Rendezvous> reserver(
            @RequestParam Long patientId,
            @Valid @RequestBody Rendezvous rendezvous
    ) {
        Rendezvous saved = rendezvousService.reserverRendezvous(patientId, rendezvous);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Obtenir détails rendez-vous
     */
    @GetMapping("/{id}")
    public ResponseEntity<Rendezvous> getRendezvous(@PathVariable Long id) {
        Rendezvous rendezvous = rendezvousService.getRendezvous(id);
        return ResponseEntity.ok(rendezvous);
    }

    /**
     * Modifier un rendez-vous
     */
    @PutMapping("/{id}")
    public ResponseEntity<Rendezvous> modifier(
            @PathVariable Long id,
            @RequestParam Long patientId,
            @RequestBody Rendezvous modification
    ) {
        Rendezvous updated = rendezvousService.modifierRendezvous(id, patientId, modification);
        return ResponseEntity.ok(updated);
    }

    /**
     * Annuler un rendez-vous
     */
    @PutMapping("/{id}/annuler")
    public ResponseEntity<Rendezvous> annuler(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        Rendezvous annule = rendezvousService.annulerRendezvous(id, userId);
        return ResponseEntity.ok(annule);
    }
}