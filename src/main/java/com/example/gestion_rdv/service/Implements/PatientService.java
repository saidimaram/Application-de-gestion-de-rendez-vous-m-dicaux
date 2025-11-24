package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Patient;
import com.example.gestion_rdv.entity.Rendezvous;
import java.util.List;

public interface PatientService {

    Patient getProfil(Long id);

    Patient updateProfil(Long id, Patient patientData);

    List<Rendezvous> consulterHistorique(Long patientId);

    List<Rendezvous> getRendezvousAVenir(Long patientId);

    List<Patient> rechercherPatients(String searchTerm);
}