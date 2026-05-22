package com.pianic.hospital.domains.patients.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import com.pianic.hospital.application.commands.AdmitPatientCommand;
import com.pianic.hospital.domains.patients.valueobject.TriageLevel;
import com.pianic.hospital.domains.persons.model.Person;
import com.pianic.hospital.domains.therapy.model.Therapy;
import com.pianic.hospital.shared.ids.PatientId;

/**
 * Represents a patient within the hospital domain.
 *
 * A patient can:
 * - receive medical therapies
 * - be assigned to hospital wards
 * - receive triage prioritization
 *
 * This entity encapsulates mutable clinical state
 * and enforces core hospital invariants.
 */

public class Patient extends Person<PatientId> {

    private TriageLevel triageLevel;

    private final List<Therapy> terapies;

    // Constructor

    public Patient(AdmitPatientCommand command) {
        super(new PatientId(), command.firstName(), command.lastName(), command.birthDate());

        this.triageLevel = TriageLevel.NOT_ASSIGNED;

        this.terapies = new java.util.ArrayList<>();
    }

    // Validate data

    // Getters

    public TriageLevel getTriageLevel() {
        return triageLevel;
    }

    public List<Therapy> getTerapies() {

        return List.copyOf(terapies);
    }

    public boolean isHigherPriorityThan(TriageLevel other) {
        return this.triageLevel.getPriority() < other.getPriority();
    }

    /**
     * Aggiunge una prescrizione al paziente.
     * @param terapy la terapia da aggiungere
     */
    public void addTerapy(Therapy terapy) {
        Objects.requireNonNull(terapy, "La terapia deve essere valida");
        this.terapies.add(terapy);
    }
}