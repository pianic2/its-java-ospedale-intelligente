package com.pianic.hospital.domains.staff.model;

import java.time.LocalDate;

import com.pianic.hospital.domains.staff.valueobject.StaffRole;

public non-sealed class HSWorker extends StaffMember {
    
    public HSWorker(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate, StaffRole.HSWORKER);
    }
    
}
