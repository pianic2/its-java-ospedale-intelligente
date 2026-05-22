package com.pianic.hospital.domains.therapy.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import com.pianic.hospital.domains.staff.model.Doctor;
import com.pianic.hospital.domains.staff.model.Nurse;

import java.time.LocalDateTime;

/**
 * Rappresenta una prescrizione medica all'interno del dominio ospedaliero.
 * 
 * Una prescrizione può:
 * - essere associata a una terapia specifica
 * - essere prescritta da un medico e somministrata da un infermiere
 * - avere una validità temporale definita (data di prescrizione e data di scadenza)
 */
public record Prescription(
        Doctor prescribedBy,
        String description,

        LocalDateTime prescribedAt,
        LocalDateTime validUntil,

        Nurse administeredBy,
        LocalDateTime administeredAt,

        List<PrescriptionElement> terapyElements) {

    public Prescription(Doctor prescribedBy, String description, LocalDateTime validUntil) {
        this(prescribedBy, description, LocalDateTime.now(), validUntil, null, null, new ArrayList<>());
        validate(prescribedBy, description, validUntil);
    }

    /**
     * Valida i parametri passati al costruttore.
     * 
     * @param prescribedBy Non può essere null e deve essere un'istanza valida di
     *                     Doctor
     * @param description  Non può essere null e deve essere una stringa non vuota
     * @param validUntil   Non può essere null e deve essere una data futura
     */
    private void validate(Doctor prescribedBy, String description, LocalDateTime validUntil) {
        Objects.requireNonNull(prescribedBy, "Passare un medico valido");
        Objects.requireNonNull(description, "Passare una descrizione valida");
        Objects.requireNonNull(validUntil, "Passare una data di validità valida");

        if (validUntil.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La data di validità deve essere futura");
        }
    }

}
