package com.pianic.hospital.infrastructure.collections.triage;

import java.util.PriorityQueue;

import com.pianic.hospital.domains.patients.model.Patient;
import com.pianic.hospital.shared.ids.PatientId;

/**
 * Una coda di priorità per i pazienti basata sui livelli di triage.
 * 
 * I pazienti con livelli di triage più alti (es. RED) avranno priorità maggiore rispetto a quelli con livelli più bassi (es. GREEN).
 * In caso di parità di livello di triage, si può utilizzare la data di nascita per stabilire la priorità (i pazienti più anziani hanno priorità maggiore).    
 */
public class TriagePriorityQueue {
    private final PriorityQueue<Patient> queue;

    public TriagePriorityQueue() {
        this.queue = new PriorityQueue<>((p1, p2) -> {
            int levelComparison = comparePatientsByTriageLevel(p1, p2);
            return levelComparison;
        });
    }

    // Comparators

    /**
     * Compares two patients based on their triage level priority.
     * @param p1 patient 1
     * @param p2 patient 2
     * @return negative if p1 has higher priority, positive if p2 has higher priority, zero if equal
     */
    private int comparePatientsByTriageLevel(Patient p1, Patient p2) {
        int comparison = Integer.compare(p1.getTriageLevel().getPriority(), p2.getTriageLevel().getPriority());
        if (comparison != 0) {
            return comparison;
        }
        return p1.getBirthDate().compareTo(p2.getBirthDate());
    }

    // Methods to manage the queue

    public void enqueue(Patient patient) {
        queue.offer(patient);
    }

    public Patient next() {
        return queue.poll();
    }

    public int size() {
        return queue.size();
    }

    public boolean contains(Patient patient) {
        return queue.contains(patient);
    }

    // Research

    public Patient findPatientById(PatientId patientId) {
        return queue.stream()
                .filter(p -> p.getId().equals(patientId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Paziente non trovato in triage"));
    }

}
