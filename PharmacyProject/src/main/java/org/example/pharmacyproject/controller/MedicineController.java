package org.example.pharmacyproject.controller;

import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.example.pharmacyproject.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    @Autowired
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

    @PostMapping
    public ResponseEntity<MedicineEntity> create(@RequestBody MedicineEntity medicine) {
        var newMedicine = medicineService.create(medicine);
        return new ResponseEntity<>(newMedicine, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        medicineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
