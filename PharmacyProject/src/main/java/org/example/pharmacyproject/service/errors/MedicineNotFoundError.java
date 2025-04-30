package org.example.pharmacyproject.service.errors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MedicineNotFoundError extends RuntimeException {
    public MedicineNotFoundError(long id) {
        super("Drug with id " + id + " does not exist");
    }
}
