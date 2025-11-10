package com.example.gestion_rdv.service;

import com.example.gestion_rdv.DTO.RegisterRequest;
import com.example.gestion_rdv.entity.User;
import com.example.gestion_rdv.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(RegisterRequest request) {
        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé");
        }

        // Valider le rôle (patient, doctor, admin)
        String role = request.getRole();
        if (role == null || role.trim().isEmpty()) {
            role = "patient"; // Rôle par défaut
        }

        if (!role.equals("patient") && !role.equals("doctor") && !role.equals("admin")) {
            throw new IllegalArgumentException("Rôle invalide. Doit être: patient, doctor ou admin");
        }

        // Créer le nouvel utilisateur
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail().toLowerCase().trim()); // Normaliser l'email
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Hash du mot de passe
        user.setRole(role.toLowerCase());

        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {
        // Chercher l'utilisateur par email
        User user = userRepository.findByEmail(email.toLowerCase().trim())
                .orElseThrow(() -> new IllegalArgumentException("Email ou mot de passe incorrect"));

        // Vérifier le mot de passe
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Email ou mot de passe incorrect");
        }

        return user;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email.toLowerCase().trim())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);

        // Mettre à jour uniquement les champs non-null
        if (updatedUser.getFullName() != null && !updatedUser.getFullName().trim().isEmpty()) {
            existingUser.setFullName(updatedUser.getFullName());
        }

        if (updatedUser.getEmail() != null && !updatedUser.getEmail().trim().isEmpty()) {
            // Vérifier que le nouvel email n'est pas déjà utilisé par un autre utilisateur
            if (!existingUser.getEmail().equals(updatedUser.getEmail())
                    && userRepository.existsByEmail(updatedUser.getEmail())) {
                throw new IllegalArgumentException("Cet email est déjà utilisé par un autre utilisateur");
            }
            existingUser.setEmail(updatedUser.getEmail().toLowerCase().trim());
        }

        if (updatedUser.getDateNaissance() != null) {
            existingUser.setDateNaissance(updatedUser.getDateNaissance());
        }

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }
        userRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email.toLowerCase().trim());
    }
}