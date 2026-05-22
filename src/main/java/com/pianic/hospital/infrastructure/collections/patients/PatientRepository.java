package com.pianic.hospital.infrastructure.collections.patients;

import java.util.List;

import com.pianic.hospital.domains.patients.model.Patient;
import com.pianic.hospital.shared.ids.PatientId;

/**
 * Repository per la gestione dei pazienti in memoria.
 */
public class PatientRepository {
    private final List<Patient> patients;

    // Constructor
    public PatientRepository() {
        this.patients = new java.util.ArrayList<>();
    }

    // Getters
    public List<Patient> getPatients() {
        return List.copyOf(this.patients);
    }

    // Setters
    public void addNew(Patient patient) {
        this.patients.add(patient);
    }

    // Research

    public Patient findById(PatientId patientId) {
        return this.patients.stream()
                .filter(p -> p.getId().equals(patientId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Paziente non trovato"));
    }

    public Patient findPatientByName(String firstName, String lastName) {
        return this.patients.stream()
                .filter(p -> p.getFirstName().equals(firstName) && p.getLastName().equals(lastName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Paziente non trovato"));
    }
}
