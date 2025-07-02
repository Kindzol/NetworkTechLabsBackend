package org.example.pharmacyproject.infrastucture.repository;

import org.example.pharmacyproject.infrastucture.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<UserEntity, Long> {
    // extends JpaRepository to provide CRUD operations for UserEntity.

    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);
}
