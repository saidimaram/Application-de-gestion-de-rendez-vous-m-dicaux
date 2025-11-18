package com.example.gestion_rdv.service.Implements;

import com.example.gestion_rdv.entity.Creneau;
import java.util.List;

public interface CreneauService {
    Creneau createCreneau(Creneau creneau);
    List<Creneau> getAllCreneaus();
    Creneau getCreneauById(Long id);
    Creneau updateCreneau(Creneau creneau);
    void deleteCreneau(Long id);
}
