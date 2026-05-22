package com.pianic.hospital.domains.staff.model;

import java.util.Objects;

import com.pianic.hospital.domains.staff.valueobject.DoctorSpecialization;
import com.pianic.hospital.domains.staff.valueobject.StaffRole;

import java.time.LocalDate;

public non-sealed class Doctor extends StaffMember {

    private DoctorSpecialization specialization;
    
    public Doctor(String firstName, String lastName, LocalDate birthDate, DoctorSpecialization specialization) {
        super(firstName, lastName, birthDate, StaffRole.DOCTOR);
        validate(specialization);
        this.specialization = specialization;
    }

    // Validation
    private void validate(DoctorSpecialization specialization) {
        Objects.requireNonNull(specialization, "La specializzazione deve essere specificata");
    }

    // Getters
    public DoctorSpecialization getSpecialization() {
        return specialization;
    }

    // Setters
    public void setSpecialization(DoctorSpecialization specialization) {
        validate(specialization);
        this.specialization = specialization;
    }
}