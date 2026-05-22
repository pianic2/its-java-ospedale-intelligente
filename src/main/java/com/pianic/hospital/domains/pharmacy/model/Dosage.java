package com.pianic.hospital.domains.pharmacy.model;

import com.pianic.hospital.domains.pharmacy.valueobject.DrugMisureUnit;

/**
 * Rappresenta un dosaggio di un farmaco all'interno del dominio ospedaliero.
 * 
 * Un dosaggio include la quantità del farmaco e l'unità di misura, ed è associato a prescrizioni mediche e terapie specifiche.
 */
public class Dosage {
    private final double amount;
    private final DrugMisureUnit unit;

    // Costruct
    
    public Dosage(double amount, DrugMisureUnit unit) {
        this.amount = amount;
        this.unit = unit;
    }

    // Getters

    public double getAmount() {
        return amount;
    }

    public DrugMisureUnit getUnit() {
        return unit;
    }
}
