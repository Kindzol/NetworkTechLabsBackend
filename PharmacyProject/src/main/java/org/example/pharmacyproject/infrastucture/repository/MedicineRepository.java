package org.example.pharmacyproject.infrastucture.repository;

import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//This gives us built-in CRUD operations (create, read, update, delete) without writing SQL

@Repository // Marks this as a database repository
public interface MedicineRepository extends JpaRepository<MedicineEntity, Long> {
}
