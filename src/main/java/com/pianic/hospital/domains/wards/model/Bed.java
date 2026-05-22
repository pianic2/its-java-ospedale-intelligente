package com.pianic.hospital.domains.wards.model;

import com.pianic.hospital.shared.ids.BedId;

/**
 * Rappresenta un letto in un reparto dell'ospedale.
 * 
 * Ogni letto ha un numero identificativo.
 */
public class Bed {
    private final BedId id;

    private final int bedNumber;

    // Constructor

    public Bed(int bedNumber) {
        this.id = new BedId();
        this.bedNumber = bedNumber;
    }

    // Getters
    
    public BedId getId() {
        return id;
    }

    public int getBedNumber() {
        return bedNumber;
    }

}
