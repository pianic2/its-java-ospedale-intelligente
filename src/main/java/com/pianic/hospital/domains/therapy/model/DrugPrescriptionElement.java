package com.pianic.hospital.domains.therapy.model;

import java.util.Objects;

import com.pianic.hospital.domains.pharmacy.model.Dosage;
import com.pianic.hospital.domains.pharmacy.model.Drug;

/**
 * Rappresenta un elemento di prescrizione farmacologica all'interno del dominio
 * ospedaliero.
 * 
 * Un elemento di prescrizione farmacologica rappresenta un singolo farmaco o
 * trattamento specifico all'interno di una prescrizione medica. Può includere
 * dettagli come dosaggio, frequenza e durata.
 */
public class DrugPrescriptionElement extends PrescriptionElement {
    private final Drug drug; // Riferimento al farmaco specifico, se applicabile
    private final Dosage dosage;
    private final String frequency;
    private final String duration;

    public DrugPrescriptionElement(String name, Drug drug, double dosage, String frequency, String duration) {
        super(name);
        validate(drug, dosage, frequency, duration);
        this.drug = drug;
        this.dosage = new Dosage(dosage, drug.getUnit());
        this.frequency = frequency;
        this.duration = duration;
    }

    // Validation
    private void validate(Drug drug, double dosage, String frequency, String duration) {
        Objects.requireNonNull(drug, "Il farmaco non può essere null");
        Objects.requireNonNull(frequency, "La frequenza non può essere null");
        Objects.requireNonNull(duration, "La durata non può essere null");

        if (dosage <= 0) {
            throw new IllegalArgumentException("Il dosaggio deve essere maggiore di zero");
        }
    }

    // Getters

    public Drug getDrug() {
        return drug;
    }

    public String getDuration() {
        return duration;
    }

    public Dosage getDosage() {
        return dosage;
    }

    public String getFrequency() {
        return frequency;
    }
}
