package com.pianic.hospital.application.triage.execution;

import com.pianic.hospital.application.triage.commands.TriageCommand;
import com.pianic.hospital.domains.patients.model.Patient;
import com.pianic.hospital.infrastructure.collections.patients.PatientRepository;
import com.pianic.hospital.infrastructure.collections.triage.TriagePriorityQueue;

/**
 * Caso d'uso per la gestione del triage dei pazienti in ingresso all'ospedale.
 * Questo caso d'uso si occupa di valutare la gravità dei pazienti e assegnare
 * loro una priorità per il trattamento, in base a criteri medici predefiniti.
 */
public class TriageUseCase {
    private final TriagePriorityQueue queue;

    private final PatientRepository patientRepository;

    public TriageUseCase(TriagePriorityQueue queue, PatientRepository patientRepository) {
        this.queue = queue;
        this.patientRepository = patientRepository;
    }

    public void execute(TriageCommand command) {
        // 1. Recupero del paziente
        Patient patient = patientRepository.findById(command.patientId());

        

    }
}
