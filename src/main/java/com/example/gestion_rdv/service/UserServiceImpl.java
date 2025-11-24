package com.example.gestion_rdv.service;
import com.example.gestion_rdv.entity.User;
import com.example.gestion_rdv.repository.UserRepository;
import com.example.gestion_rdv.service.Implements.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;


    public UserServiceImpl(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }


    @Override
    public User registerUser(User user) throws Exception {
        if (repo.existsByEmail(user.getEmail())) {
            throw new Exception("Email déjà utilisé !");
        }
        user.setMot_de_passe(encoder.encode(user.getMot_de_passe()));
        if (user.getRole() == null) user.setRole("VISITOR");
        return repo.save(user);
    }

}

