package org.example.pharmacyproject.infrastucture.repository;

import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineRepository extends JpaRepository<MedicineEntity, Long> {
}
