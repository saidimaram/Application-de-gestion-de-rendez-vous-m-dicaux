package com.example.gestion_rdv.controllers;



import com.example.gestion_rdv.entity.Medecin;
import com.example.gestion_rdv.service.Implements.MedecinService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medecins")
@RequiredArgsConstructor
public class MedecinController {
    private final MedecinService medecinService;


    @PostMapping("/create")
    public Medecin create(@RequestBody Medecin medecin) {
        return medecinService.createMedecin(medecin);
    }


    @GetMapping("/getAll")
    public List<Medecin> getAll() {
        return medecinService.getAllMedecins();
    }


    @GetMapping("/{id}")
    public Medecin getById(@PathVariable Long id) {
        return medecinService.getMedecinById(id);
    }


    @PutMapping("/{id}")
    public Medecin update(@PathVariable Long id, @RequestBody Medecin medecin) {
        return medecinService.updateMedecin(id, medecin);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        medecinService.deleteMedecin(id);
    }


}
