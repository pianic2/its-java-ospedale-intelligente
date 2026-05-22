package com.pianic.hospital.application.commands;

import java.time.LocalDate;

/**
 * Comando per ammettere un paziente in ospedale.
 * Contiene le informazioni necessarie per creare un nuovo paziente e ammetterlo in ospedale.
 */
public record AdmitPatientCommand(
        String firstName,
        String lastName,
        LocalDate birthDate
) {
    
}
