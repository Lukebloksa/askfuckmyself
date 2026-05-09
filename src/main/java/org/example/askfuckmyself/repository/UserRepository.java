package org.example.askfuckmyself.repository;

import org.example.askfuckmyself.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    boolean existsByEmail(String email);

    Optional<UserEntity> findByEmail(String email);

    UserEntity findByUserId(int userId);
}
