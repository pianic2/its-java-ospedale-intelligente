package com.pianic.hospital.infrastructure.collections.wards;

import java.util.HashMap;
import java.util.Map;

import com.pianic.hospital.domains.wards.model.BedAssignment;
import com.pianic.hospital.shared.ids.BedId;
import com.pianic.hospital.shared.ids.PatientId;

/**
 * Registry per tenere traccia dell'occupazione dei letti in un reparto di un
 * ospedale.
 * 
 * Il registro mantiene una mappatura tra i pazienti (`PatientId`) e i letti
 * (`BedId`) a cui sono assegnati.
 */
public class WardOccupancyRegistry {
    private final Map<PatientId, BedId> wardOccupancy;

    public WardOccupancyRegistry() {
        this.wardOccupancy = new HashMap<>();
    }

    // Getters

    public Map<PatientId, BedId> getWardOccupancy() {
        return Map.copyOf(wardOccupancy);
    }

    // Methods

    /**
     * Assegna un paziente a un letto nel registro di occupazione dei letti.
     * 
     * @param patientId
     * @param bedId
     * @return Record BedAssignment 
     */
    public BedAssignment assignBedToPatient(PatientId patientId, BedId bedId) {

        if (wardOccupancy.containsValue(bedId)) {
            throw new IllegalArgumentException("Il letto è già occupato da un altro paziente.");
        }

        BedAssignment bedAssignment = new BedAssignment(patientId, bedId);

        wardOccupancy.put(bedAssignment.getPatientId(), bedAssignment.getBedId());

        return bedAssignment;
    }

    /**
     * Rilascia un paziente dal registro di occupazione dei letti.
     * 
     * @param patientId
     */
    public void releasePatient(PatientId patientId) {
        if (!wardOccupancy.containsKey(patientId)) {
            throw new IllegalArgumentException("Il paziente non è assegnato a nessun letto.");
        }

        wardOccupancy.remove(patientId);
    }
}
