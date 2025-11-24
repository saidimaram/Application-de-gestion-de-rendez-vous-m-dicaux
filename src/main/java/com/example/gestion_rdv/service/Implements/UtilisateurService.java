package com.example.gestion_rdv.service.Implements;


import com.example.gestion_rdv.entity.Patient;

import java.util.Map;

public interface UtilisateurService {

    /**
     * Inscription d'un nouveau patient
     * @param patient Le patient à inscrire
     * @return Le patient inscrit
     */
    Patient inscrirePatient(Patient patient);

    /**
     * Authentification d'un utilisateur
     * @param email L'email de l'utilisateur
     * @param password Le mot de passe
     * @return Les informations de l'utilisateur connecté
     */
    Map<String, Object> login(String email, String password);

    /**
     * Vérifier si un email existe déjà
     * @param email L'email à vérifier
     * @return true si l'email existe, false sinon
     */
    boolean emailExists(String email);
}