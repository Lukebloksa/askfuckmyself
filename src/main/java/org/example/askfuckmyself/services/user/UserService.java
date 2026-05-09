package org.example.askfuckmyself.services.user;

import org.example.askfuckmyself.model.UserEntity;

import java.util.List;

public interface UserService {

    public List<UserEntity> getAllUsers();

    public UserEntity getUserById(int userId);
}
