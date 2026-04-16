package org.example.askfuckmyself.services.auth;

import org.example.askfuckmyself.model.UserEntity;

import java.time.LocalDateTime;

public interface RegisterService {

    /*
     * Create Account
     */
    public UserEntity registerUser(String email, String password, String fullName, String bio, int picture);
}
