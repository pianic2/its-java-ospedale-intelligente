package com.pianic.hospital.domains.staff.model;

import java.time.LocalDate;

import com.pianic.hospital.domains.staff.valueobject.StaffRole;

public non-sealed class Nurse extends StaffMember {
    
    public Nurse(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate, StaffRole.NURSE);
    }
}
