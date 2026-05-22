package com.pianic.hospital.domains.appointments.model;

import com.pianic.hospital.domains.patients.model.Patient;
import com.pianic.hospital.domains.staff.model.StaffMember;
import com.pianic.hospital.domains.therapy.model.Therapy;
import com.pianic.hospital.shared.ids.AppointmentId;
import com.pianic.hospital.shared.ids.PatientId;

import java.util.Objects;
import java.time.LocalDateTime;

/**
 * Rappresenta un appuntamento all'interno del dominio ospedaliero.
 * 
 * Un appuntamento è associato a un paziente, a un professionista sanitario e a
 * una terapia specifica. Include informazioni sul tipo di appuntamento e
 * eventuali note aggiuntive.
 */
public class Appointment {
    /**
     * Tipo di appuntamento.
     */
    public enum AppointmentType {
        CONSULTATION,
        SURGERY,
        THERAPY_SESSION,
        DIAGNOSTIC_TEST
    }

    private final AppointmentId id;

    private final Patient patient;
    private final StaffMember healthcareProfessional;
    private final Therapy therapy;

    private final AppointmentType type;
    private final String notes; // Massimo 1000 caratteri

    private LocalDateTime scheduledAt;

    public Appointment(Patient patient, StaffMember healthcareProfessional, Therapy therapy, AppointmentType type,
            String notes, LocalDateTime scheduledAt) {
        validate(patient, healthcareProfessional, therapy, type, notes, scheduledAt);

        this.id = new AppointmentId();
        this.patient = patient;
        this.healthcareProfessional = healthcareProfessional;
        this.therapy = therapy;
        this.type = type;
        this.notes = notes;
        this.scheduledAt = scheduledAt;
    }

    /**
     * Valida i dati dell'appuntamento al momento della creazione.
     * @param patient non null, deve essere un paziente esistente
     * @param healthcareProfessional non null, deve essere un membro dello staff esistente
     * @param therapy non null, deve essere una terapia esistente
     * @param type non null, deve essere uno dei valori definiti in AppointmentType
     * @param notes può essere null, ma se presente non può superare i 1000 caratteri
     * @param scheduledAt non null, deve essere una data e ora futura
     */
    private void validate(Patient patient, StaffMember healthcareProfessional, Therapy therapy, AppointmentType type,
            String notes, LocalDateTime scheduledAt) {
        Objects.requireNonNull(patient, "Il paziente deve essere specificato");
        Objects.requireNonNull(healthcareProfessional, "Il professionista sanitario deve essere specificato");
        Objects.requireNonNull(therapy, "La terapia deve essere specificata");
        Objects.requireNonNull(type, "Il tipo di appuntamento deve essere specificato");
        Objects.requireNonNull(scheduledAt, "La data e ora dell'appuntamento devono essere specificate");

        if (notes != null && notes.length() > 1000) {
            throw new IllegalArgumentException("Le note non possono superare i 1000 caratteri");
        }
        if (scheduledAt.isBefore(LocalDateTime.now().plus(1, java.time.temporal.ChronoUnit.DAYS))) {
            throw new IllegalArgumentException("La data e ora dell'appuntamento devono essere nel futuro");
        }
    }

    // Getters
    public AppointmentId getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public PatientId getPatientId() {
        return patient.getId();
    }

    public StaffMember getHealthcareProfessional() {
        return healthcareProfessional;
    }

    public Therapy getTherapy() {
        return therapy;
    }

    public AppointmentType getType() {
        return type;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }
}
