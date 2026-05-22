package com.pianic.hospital.domains.therapy.model;

/**
 * Rappresenta un elemento di terapia all'interno del dominio ospedaliero.
 * 
 * Un elemento di terapia può:
 * - rappresentare un singolo farmaco o trattamento all'interno di una prescrizione
 * - includere dettagli come dosaggio, frequenza e durata
 */
public abstract class PrescriptionElement {
    private final String medicationName;

    public PrescriptionElement(String medicationName) {
        this.medicationName = medicationName;
    }

    public String getMedicationName() {
        return medicationName;
    }
}
