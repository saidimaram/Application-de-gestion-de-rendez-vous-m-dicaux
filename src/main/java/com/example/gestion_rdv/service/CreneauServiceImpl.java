package com.example.gestion_rdv.service;

import com.example.gestion_rdv.entity.Creneau;
import com.example.gestion_rdv.repository.CreneauRepository;
import com.example.gestion_rdv.service.Implements.CreneauService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreneauServiceImpl implements CreneauService {

    @Autowired
     CreneauRepository creneauRepository;

    @Override
    public Creneau createCreneau(Creneau Creneau) {
        return creneauRepository.save(Creneau);
    }
    @Override
    public List<Creneau> getAllCreneaus() {
        return creneauRepository.findAll();
    }

    @Override
    public Creneau getCreneauById(Long id) {
        return creneauRepository.findById(id).get();
    }

    @Override
    public Creneau updateCreneau(Creneau creneau) {
        return creneauRepository.saveAndFlush(creneau);
    }

    @Override
    public void deleteCreneau(Long id) {
        creneauRepository.deleteById(id);
    }
}
