package org.example.askfuckmyself.services.auth;

import org.example.askfuckmyself.model.UserEntity;

public interface LogInService {

    /*
     * log in
     */
    public UserEntity logIn(String email, String password);
}
