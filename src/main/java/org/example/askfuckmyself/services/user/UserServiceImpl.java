package org.example.askfuckmyself.services.user;

import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserEntity> getAllUsers() {
        List<UserEntity> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);
        return users;
    }

    @Override
    public UserEntity getUserById(int userId) {
        UserEntity user = new UserEntity();
        userRepository.findByUserId(userId);
        return user;
    }
}
