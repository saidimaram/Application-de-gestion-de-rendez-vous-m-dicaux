package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Specialite;

import java.util.List;

public interface SpecialiteService {
    Specialite createSpecialite(Specialite specialite);
    List<Specialite> getAllSpecialites();
    Specialite getSpecialiteById(Long id);
    Specialite updateSpecialite(Specialite specialite);
    void deleteSpecialite(Long id);
}
