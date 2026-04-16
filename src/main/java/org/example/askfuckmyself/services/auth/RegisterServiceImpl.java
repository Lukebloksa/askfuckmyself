package org.example.askfuckmyself.services.auth;

import jakarta.transaction.Transactional;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegisterServiceImpl implements RegisterService {

    private final UserRepository userRepository;

    public RegisterServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserEntity registerUser(String email, String password, String fullName, String bio, int picture) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("User already has this email address");
        }

        String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());
        UserEntity user = new UserEntity();

        user.setEmail(email);
        user.setHashedPassword(passwordHash);
        user.setFullName(fullName);
        user.setBio(bio);
        user.setPicture(picture);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

}
