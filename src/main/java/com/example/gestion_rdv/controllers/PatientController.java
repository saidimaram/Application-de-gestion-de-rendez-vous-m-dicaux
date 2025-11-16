package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.service.Implements.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    // Injection par l'interface (recommandé)
    private final PatientService patientService;

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getProfil(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getProfil(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updateProfil(
            @PathVariable Long id,
            @RequestBody @Valid Patient patientData) {
        return ResponseEntity.ok(patientService.updateProfil(id, patientData));
    }

    @GetMapping("/{id}/historique")
    public ResponseEntity<List<Rendezvous>> consulterHistorique(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.consulterHistorique(id));
    }

    @GetMapping("/{id}/rendez-vous-a-venir")
    public ResponseEntity<List<Rendezvous>> getRendezvousAVenir(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getRendezvousAVenir(id));
    }

    @GetMapping("/rechercher")
    public ResponseEntity<List<Patient>> rechercherPatients(
            @RequestParam(required = false) String q) {
        return ResponseEntity.ok(patientService.rechercherPatients(q));
    }
}