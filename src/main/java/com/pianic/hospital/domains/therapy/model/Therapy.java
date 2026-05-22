package com.pianic.hospital.domains.therapy.model;

import java.util.ArrayList;
import java.util.List;

import com.pianic.hospital.domains.staff.model.Doctor;

import java.time.LocalDateTime;

/**
 * Rappresenta una terapia medica all'interno del dominio ospedaliero.
 * 
 * Una terapia può:
 * - includere più prescrizioni mediche
 * - essere associata a diagnosi e anamnesi del paziente
 * - essere parte integrante del percorso di cura del paziente
 */
public class Therapy {
    private final List<Prescription> prescriptions= new ArrayList<>(); // Prescrizioni mediche associate alla terapia
    private final List<String> diagnosis= new ArrayList<>(); // Diagnosi associate alla terapia
    private final List<String> medicalHistories= new ArrayList<>(); // Anamnesi del paziente

    private final String createdAt = LocalDateTime.now().toString();
    private final Doctor createdBy;

    public Therapy(Doctor createdBy) {
        this.createdBy = createdBy;
    }

    // Getters
    public List<Prescription> getPrescriptions() {
        return List.copyOf(prescriptions);
    }

    public List<String> getDiagnosis() {
        return List.copyOf(diagnosis);
    }

    public List<String> getMedicalHistories() {
        return List.copyOf(medicalHistories);
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public Doctor getCreatedBy() {
        return createdBy;
    }
}
