package org.example.pharmacyproject.infrastucture.repository;

import org.example.pharmacyproject.infrastucture.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<UserEntity, Long> {
    // This interface extends JpaRepository to provide CRUD operations for UserEntity.
    // It can also include custom query methods if needed.
    // For example, you can add a method to find a user by username:
    Optional<UserEntity> findByUsername(String username);
    boolean existsByUsername(String username);
}
