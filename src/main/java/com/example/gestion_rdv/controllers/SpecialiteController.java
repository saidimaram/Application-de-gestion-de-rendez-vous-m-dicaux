package com.example.gestion_rdv.controllers;

import com.example.gestion_rdv.entity.Specialite;
import com.example.gestion_rdv.service.Implements.SpecialiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/specialites")
@CrossOrigin("*")
public class SpecialiteController {

    @Autowired
    private SpecialiteService specialiteService;

    @PostMapping("/create")
    public Specialite create(@RequestBody Specialite s) {
        return specialiteService.createSpecialite(s);
    }

    @GetMapping("/getAll")
    public List<Specialite> getAll() {
        return specialiteService.getAllSpecialites();
    }

    @GetMapping("/{id}")
    public Specialite getById(@PathVariable Long id) {
        return specialiteService.getSpecialiteById(id);
    }

    @PutMapping("/{id}")
    public Specialite update(@PathVariable Long id, @RequestBody Specialite s) {
        s.setId(id);
        return specialiteService.updateSpecialite(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        specialiteService.deleteSpecialite(id);
    }
}
