package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.entity.Utilisateur;
import com.example.gestion_rdv.entity.enums.Role;
import com.example.gestion_rdv.exception.ResourceAlreadyExistsException;
import com.example.gestion_rdv.exception.ResourceNotFoundException;
import com.example.gestion_rdv.exception.UnauthorizedException;
import com.example.gestion_rdv.repository.PatientRepository;
import com.example.gestion_rdv.repository.UtilisateurRepository;
import com.example.gestion_rdv.service.Implements.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
@RequiredArgsConstructor
public class UtilisateurServiceImp implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Patient inscrirePatient(Patient patient) {
        if (utilisateurRepository.existsByEmail(patient.getEmail())) {
            throw new ResourceAlreadyExistsException("Cet email est déjà utilisé");
        }

        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        patient.setRole(Role.PATIENT);

        return patientRepository.save(patient);
    }

    @Override
    public Map<String, Object> login(String email, String password) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        if (!passwordEncoder.matches(password, utilisateur.getPassword())) {
            throw new UnauthorizedException("Email ou mot de passe incorrect");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", utilisateur.getId());
        response.put("nom", utilisateur.getNom());
        response.put("prenom", utilisateur.getPrenom());
        response.put("email", utilisateur.getEmail());
        response.put("role", utilisateur.getRole());
        response.put("message", "Connexion réussie");

        return response;
    }

    @Override
    public boolean emailExists(String email) {
        return utilisateurRepository.existsByEmail(email);
    }
}