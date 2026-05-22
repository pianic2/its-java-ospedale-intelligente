package com.pianic.hospital.domains.staff.model;

import java.time.LocalDate;
import java.util.Objects;

import com.pianic.hospital.domains.persons.model.Person;
import com.pianic.hospital.domains.staff.valueobject.StaffRole;
import com.pianic.hospital.shared.ids.StaffMemberId;

public sealed abstract class StaffMember extends Person<StaffMemberId> permits Doctor, Nurse, HSWorker, Administrative {

    private final StaffRole role;

    public StaffMember(String firstName, String lastName, LocalDate birthDate, StaffRole role) {
        super(new StaffMemberId(), firstName, lastName, birthDate);

        validate(role);

        this.role = role;
    }

    // Validazione dei dati

    /**
     * Valida i dati del membro dello staff al momento della creazione.
     * @param role non null, deve essere uno dei valori definiti in StaffRole
     */
    private void validate(StaffRole role) {
        Objects.requireNonNull(role, "Il ruolo non può essere null");
    }

    // Getters
    
    public StaffRole getRole() {
        return this.role;
    }
} 