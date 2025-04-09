package org.example.pharmacyproject.service;

import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.example.pharmacyproject.infrastucture.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Responsible for business logic.
// It interacts with the database via the MedicineRepository and ensures validation

@Service // Marks this as a service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    // Spring injects MedicineRepository here
    //MedicineRepository is injected via constructor dependency injection using @Autowired.
    @Autowired
    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public List<MedicineEntity> getAll() {
        return medicineRepository.findAll();
    }
    public MedicineEntity getOne(long id) {
        return medicineRepository.findById(id).orElseThrow(() -> new IllegalStateException("Medicine with id " + id + " does not exist"));
    }
    public MedicineEntity create(MedicineEntity medicine) {
        return medicineRepository.save(medicine);
    }
    public void delete(long id) {
       if(!medicineRepository.existsById(id)){
           throw new IllegalStateException("Medicine with id " + id + " does not exist");
    }
        medicineRepository.deleteById(id);
}
}
