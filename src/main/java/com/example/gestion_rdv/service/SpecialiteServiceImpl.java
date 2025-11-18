package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Specialite;
import com.example.gestion_rdv.repository.SpecialiteRepository;
import com.example.gestion_rdv.service.Implements.SpecialiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialiteServiceImpl implements SpecialiteService {

    @Autowired
    SpecialiteRepository specialiteRepository;

    @Override
    public Specialite createSpecialite(Specialite Specialite) {
        return specialiteRepository.save(Specialite);
    }
    @Override
    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }

    @Override
    public Specialite getSpecialiteById(Long id) {
        return specialiteRepository.findById(id).get();
    }

    @Override
    public Specialite updateSpecialite(Specialite specialite) {
        return specialiteRepository.saveAndFlush(specialite);
    }

    @Override
    public void deleteSpecialite(Long id) {
        specialiteRepository.deleteById(id);
    }
}
