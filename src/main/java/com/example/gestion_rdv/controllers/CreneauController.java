package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Creneau;
import com.example.gestion_rdv.service.Implements.CreneauService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/creneaux")
@CrossOrigin("*")
public class CreneauController {
    @Autowired
    private CreneauService creneauService;

    @PostMapping("/create")
    public Creneau create(@RequestBody Creneau c) {
        return creneauService.createCreneau(c);
    }

    @GetMapping("/getAll")
    public List<Creneau> getAll() {
        return creneauService.getAllCreneaus();
    }

    @GetMapping("/{id}")
    public Creneau getById(@PathVariable Long id) {
        return creneauService.getCreneauById(id);
    }

    @PutMapping("/{id}")
    public Creneau update(@PathVariable Long id, @RequestBody Creneau c) {
        c.setId(id);
        return creneauService.updateCreneau(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        creneauService.deleteCreneau(id);
    }
}
