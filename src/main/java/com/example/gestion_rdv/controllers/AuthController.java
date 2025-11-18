package com.example.gestion_rdv.controller;


import com.example.gestion_rdv.entity.User;
import com.example.gestion_rdv.service.Implementations.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User req) {
        try {
            User saved = service.registerUser(req);
            saved.setMot_de_passe(null); // on cache le mot de passe
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
