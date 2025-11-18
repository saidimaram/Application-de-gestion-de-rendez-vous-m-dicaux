package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.service.Implements.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AuthController {

    private final UtilisateurService utilisateurService;

    /**
     * Inscription Patient
     */
    @PostMapping("/register/patient")
    public ResponseEntity<Patient> registerPatient(@Valid @RequestBody Patient patient) {
        Patient saved = utilisateurService.inscrirePatient(patient);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Connexion (Patient ou Médecin)
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        Map<String, Object> response = utilisateurService.login(email, password);
        return ResponseEntity.ok(response);
    }

    /**
     * Vérifier email
     */
    @GetMapping("/check-email")
    public ResponseEntity<Boolean> checkEmail(@RequestParam String email) {
        boolean exists = utilisateurService.emailExists(email);
        return ResponseEntity.ok(exists);
    }
}