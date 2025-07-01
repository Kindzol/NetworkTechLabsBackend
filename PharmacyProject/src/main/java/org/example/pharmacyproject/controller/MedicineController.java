package org.example.pharmacyproject.controller;

import jakarta.validation.Valid;
import org.example.pharmacyproject.controller.dto.MedicineDTO;
import org.example.pharmacyproject.infrastucture.entity.MedicineEntity;
import org.example.pharmacyproject.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//handles HTTP requests related to medicines, it delegates the actual work to the MedicineService
@RestController // Marks this as a controller
@RequestMapping("/api/medicines") //defines the base URL for all endpoints
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("isAuthenticated()") //requires authentication for all endpoints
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

    @GetMapping(value = "/{id}")
    @PreAuthorize("permitAll()")
    public MedicineEntity getOne(@PathVariable long id) {
        return medicineService.getOne(id);
    }

//    @PostMapping
//    public ResponseEntity<MedicineEntity> create(@RequestBody MedicineEntity medicine) {
//        var newMedicine = medicineService.create(medicine);
//        return new ResponseEntity<>(newMedicine, HttpStatus.CREATED);
//    }

//    @GetMapping
//    public List<MedicineDTO> getAllMedicines() {
//        return medicineService.getAll().stream().map(medicine -> {
//            MedicineDTO dto = new MedicineDTO();
//            dto.setSerialNumber(medicine.getSerialNumber());
//            dto.setName(medicine.getName());
//            dto.setCategory(medicine.getCategory());
//            dto.setManufacturer(medicine.getManufacturer());
//            dto.setDescription(medicine.getDescription());
//            dto.setExpirationDate(medicine.getExpirationDate());
//            dto.setDosageForm(medicine.getDosageForm());
//            dto.setStrength(medicine.getStrength());
//            dto.setIngredients(medicine.getIngredients());
//            dto.setPrice(medicine.getPrice());
//            return dto;
//        }).toList();
//    }
//
//    @GetMapping("/{id}")
//    public MedicineDTO getOne(@PathVariable long id) {
//        MedicineEntity medicine = medicineService.getOne(id);
//        MedicineDTO dto = new MedicineDTO();
//        dto.setSerialNumber(medicine.getSerialNumber());
//        dto.setName(medicine.getName());
//        dto.setCategory(medicine.getCategory());
//        dto.setManufacturer(medicine.getManufacturer());
//        dto.setDescription(medicine.getDescription());
//        dto.setExpirationDate(medicine.getExpirationDate());
//        dto.setDosageForm(medicine.getDosageForm());
//        dto.setStrength(medicine.getStrength());
//        dto.setIngredients(medicine.getIngredients());
//        dto.setPrice(medicine.getPrice());
//        return dto;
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

    @PatchMapping("/{id}")
    public ResponseEntity<MedicineEntity> update(
            @PathVariable long id,
            @Valid @RequestBody MedicineDTO medicineDTO) {
        MedicineEntity updated = medicineService.update(id, medicineDTO);
        return ResponseEntity.ok(updated);
    }
}
