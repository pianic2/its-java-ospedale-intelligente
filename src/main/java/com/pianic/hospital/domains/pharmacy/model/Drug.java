package com.pianic.hospital.domains.pharmacy.model;

import java.util.Objects;

import com.pianic.hospital.domains.pharmacy.valueobject.DrugMisureUnit;
import com.pianic.hospital.shared.ids.DrugId;

/**
 * Rappresenta un farmaco all'interno del dominio ospedaliero.
 * 
 * Un farmaco include dettagli come nome, descrizione, sostanza attiva e unità di misura.
 * Può essere associato a prescrizioni mediche e terapie specifiche, e può essere gestito all'interno del sistema di farmacia dell'ospedale.
 */
public class Drug {

    private final DrugId id;

    private final String name;
    private String description;

    private final String activeSubstance;
    private final DrugMisureUnit unit;

    public Drug(String name, String description, String activeSubstance, DrugMisureUnit unit) {
        validate(name, description, activeSubstance, unit);

        this.name = name;
        this.description = description;
        this.activeSubstance = activeSubstance;
        this.unit = unit;

        this.id = new DrugId();
    }

    // Validazione dei dati
    private void validate(String name, String description, String activeSubstance, DrugMisureUnit unit) {
        Objects.requireNonNull(name, "Il nome del farmaco non e valido");
        Objects.requireNonNull(description, "La descrizione del farmaco non e valida");
        Objects.requireNonNull(activeSubstance, "La sostanza attiva del farmaco non e valida");
        Objects.requireNonNull(unit, "L'unita di misura del farmaco non e valida");
    }

    // Getters

    public DrugId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getActiveSubstance() {
        return activeSubstance;
    }

    public DrugMisureUnit getUnit() {
        return unit;
    }

    // Setter

    public void setDescription(String description) {
        Objects.requireNonNull(description, "La descrizione del farmaco non e valida");
        
        this.description = description;
    }

    // Override equals and hashCode based on id

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Drug drug = (Drug) o;
        return id.equals(drug.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
