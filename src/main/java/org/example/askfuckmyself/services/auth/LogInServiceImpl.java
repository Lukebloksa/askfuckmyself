package org.example.askfuckmyself.services.auth;

import jakarta.transaction.Transactional;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class LogInServiceImpl implements LogInService {

    private final UserRepository userRepository;

    public LogInServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserEntity logIn(String email, String password) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Uživatel s tímto e-mailem neexistuje"));

        if (!BCrypt.checkpw(password, user.getHashedPassword())) {
            throw new RuntimeException("Neplatné heslo!");
        }

        return user;
    }
}
