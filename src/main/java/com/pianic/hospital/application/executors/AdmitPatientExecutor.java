package com.pianic.hospital.application.executors;

import com.pianic.hospital.application.commands.AdmitPatientCommand;
import com.pianic.hospital.domains.patients.model.Patient;
import com.pianic.hospital.infrastructure.collections.patients.PatientRepository;

/**
 * Executor per gestire l'ammissione di un paziente in ospedale.
 * 
 * Questo executor si occupa di eseguire il comando `AdmitPatientCommand`, che
 * contiene le informazioni necessarie per ammettere un paziente. Se il paziente
 * esiste già, viene creato un nuovo accesso al reparto. Se il paziente non
 * esiste, viene creato un nuovo record per il paziente e viene ammesso al
 * pronto soccorso ed inizia il triage.
 */
public class AdmitPatientExecutor {
    private final PatientRepository patientRepository;

    public AdmitPatientExecutor(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /**
     * Esegue il comando per ammettere un paziente in ospedale.
     * 
     * @param command Il comando contenente le informazioni del paziente da
     *                ammettere.
     */
    public void execute(AdmitPatientCommand command) {
        try {
            Patient patient = new Patient(command);
            patientRepository.addNew(patient);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
