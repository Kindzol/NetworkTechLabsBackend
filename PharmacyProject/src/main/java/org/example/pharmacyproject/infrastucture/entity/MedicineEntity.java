package org.example.pharmacyproject.infrastucture.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

//This class maps Java objects to database records

@Entity
@Table(name="medicines", schema = "pharmacy")
public class MedicineEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //defines a unique ID that auto-increments
    @Id
    @Column(name="id")
    private long id;

    @Basic
    @Column(name="serialNumber", unique=true)
    private String serialNumber;

    @Basic
    @Column(name="name")
    private String name;

    @Basic
    @Column(name="category")
    private String category ;

    @Basic
    @Column(name="manufacturer")
    private String manufacturer;

    @Basic
    @Column(name="description")
    private String description ;

    @Basic
    @Column(name="expirationDate")
    private LocalDate expirationDate;

    @Basic
    @Column(name="dosageForm") //e.g. Tablet, Syrup
    private String dosageForm;

    @Basic
    @Column(name="strength") //e.g. 500mg, 1ml
    private String strength;

    @Basic
    @Column(name="ingredients")
    private String ingredients;

    @Basic
    @Column(name="price", precision = 10, scale = 2)
    private BigDecimal price;


    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getDosageForm() {
        return dosageForm;
    }

    public void setDosageForm(String dosageForm) {
        this.dosageForm = dosageForm;
    }

    public String getStrength() {
        return strength;
    }

    public void setStrength(String strength) {
        this.strength = strength;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
