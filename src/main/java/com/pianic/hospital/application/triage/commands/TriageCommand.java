package com.pianic.hospital.application.triage.commands;

import com.pianic.hospital.shared.ids.PatientId;

/**
 * Command per eseguire il triage di un paziente all'interno dell'ospedale.
 * Contiene i sintomi del paziente da valutare.
 */
public record TriageCommand(
    PatientId patientId,
    String symptoms
) {
    
}
