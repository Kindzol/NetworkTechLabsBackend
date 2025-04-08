package org.example.pharmacyproject.controller;

import jakarta.validation.Valid;
import org.example.pharmacyproject.MedicineDTO;
import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.example.pharmacyproject.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//handles HTTP requests related to medicines, it delegates the actual work to the MedicineService
@RestController // Marks this as a controller
@RequestMapping("/api/medicines") //defines the base URL for all endpoints
@Validated
public class MedicineController { //acts as the entry point for API calls

    private final MedicineService medicineService;

    @Autowired  // Spring injects MedicineService here
    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @GetMapping
    public List<MedicineEntity> getAllMedicines() {
        return medicineService.getAll();
    }

    @GetMapping("/{id}")
    public MedicineEntity getOne(@PathVariable long id) {
        return medicineService.getOne(id);
    }

//    @PostMapping
//    public ResponseEntity<MedicineEntity> create(@RequestBody MedicineEntity medicine) {
//        var newMedicine = medicineService.create(medicine);
//        return new ResponseEntity<>(newMedicine, HttpStatus.CREATED);
//    }

    @PostMapping
    public ResponseEntity<MedicineEntity> create(@Valid @RequestBody MedicineDTO medicineDTO) {
        MedicineEntity medicine = new MedicineEntity();
        medicine.setSerialNumber(medicineDTO.getSerialNumber());
        medicine.setName(medicineDTO.getName());
        medicine.setCategory(medicineDTO.getCategory());
        medicine.setManufacturer(medicineDTO.getManufacturer());
        medicine.setDescription(medicineDTO.getDescription());
        medicine.setExpirationDate(medicineDTO.getExpirationDate());
        medicine.setDosageForm(medicineDTO.getDosageForm());
        medicine.setStrength(medicineDTO.getStrength());
        medicine.setIngredients(medicineDTO.getIngredients());
        medicine.setPrice(medicineDTO.getPrice());

        var newMedicine = medicineService.create(medicine);
        return new ResponseEntity<>(newMedicine, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        medicineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
