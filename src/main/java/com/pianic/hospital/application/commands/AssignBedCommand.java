package com.pianic.hospital.application.commands;

import com.pianic.hospital.shared.ids.BedId;
import com.pianic.hospital.shared.ids.PatientId;

/**
 * Comando per eseguire l'assegnazione di un letto a un paziente.
 * Contiene l'identificativo del paziente e del letto da assegnare. 
 */
public record AssignBedCommand(
    PatientId patientId,
    BedId bedId
) {
}