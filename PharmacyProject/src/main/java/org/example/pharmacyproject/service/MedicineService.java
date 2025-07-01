package org.example.pharmacyproject.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.pharmacyproject.controller.dto.MedicineDTO;
import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.example.pharmacyproject.infrastucture.repository.MedicineRepository;
import org.example.pharmacyproject.service.errors.MedicineNotFoundError;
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
        return medicineRepository.findById(id).orElseThrow(() -> new MedicineNotFoundError(id));
    }
    public MedicineEntity create(MedicineEntity medicine) {
        return medicineRepository.save(medicine);
    }
    public void delete(long id) {
       if(!medicineRepository.existsById(id)){
           throw new MedicineNotFoundError(id);
    }
        medicineRepository.deleteById(id);
}

    public MedicineEntity update(long id, MedicineDTO dto) {
        MedicineEntity medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medicine not found"));
        medicine.setSerialNumber(dto.getSerialNumber());
        medicine.setName(dto.getName());
        medicine.setCategory(dto.getCategory());
        medicine.setManufacturer(dto.getManufacturer());
        medicine.setDescription(dto.getDescription());
        medicine.setExpirationDate(dto.getExpirationDate());
        medicine.setDosageForm(dto.getDosageForm());
        medicine.setStrength(dto.getStrength());
        medicine.setIngredients(dto.getIngredients());
        medicine.setPrice(dto.getPrice());
        return medicineRepository.save(medicine);
    }
}
