package com.pianic.hospital.domains.wards.model;

import com.pianic.hospital.shared.ids.BedId;
import com.pianic.hospital.shared.ids.PatientId;

public record BedAssignment(BedId bedId, PatientId patientId) {

    public BedAssignment(BedId bedId, PatientId patientId) {
        this.bedId = bedId;
        this.patientId = patientId;
    }

    public BedId getBedId() {
        return bedId;
    }

    public PatientId getPatientId() {
        return patientId;
    }
}