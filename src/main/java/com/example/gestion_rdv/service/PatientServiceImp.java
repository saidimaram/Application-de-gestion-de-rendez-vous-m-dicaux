package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.entity.Rendezvous;
import com.example.gestion_rdv.exception.ResourceNotFoundException;
import com.example.gestion_rdv.repository.PatientRepository;
import com.example.gestion_rdv.service.Implements.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientServiceImp implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient getProfil(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));
    }

    @Override
    public Patient updateProfil(Long id, Patient patientData) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));

        patient.setNom(patientData.getNom());
        patient.setPrenom(patientData.getPrenom());
        patient.setTelephone(patientData.getTelephone());
        patient.setAdresse(patientData.getAdresse());
        patient.setDateNaissance(patientData.getDateNaissance());

        return patientRepository.save(patient);
    }

    @Override
    public List<Rendezvous> consulterHistorique(Long patientId) {
        Patient patient = patientRepository.findByIdWithRendezvous(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));

        return patient.getHistorique();
    }

    @Override
    public List<Rendezvous> getRendezvousAVenir(Long patientId) {
        Patient patient = patientRepository.findByIdWithRendezvous(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));

        return patient.getRendezvousAVenir();
    }

    @Override
    public List<Patient> rechercherPatients(String searchTerm) {
        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            return patientRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(
                    searchTerm, searchTerm
            );
        }
        return patientRepository.findAll();
    }
}