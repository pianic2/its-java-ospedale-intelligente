package com.pianic.hospital.infrastructure.collections.appointments;

import java.util.Objects;

import com.pianic.hospital.domains.appointments.model.Appointment;

import java.util.ArrayList;
import java.util.List;

/**
 * Rappresenta una collezione di appuntamenti all'interno dell'ospedale.
 */
public class AppointmentIndex {
    private final List<Appointment> appointments;

    public AppointmentIndex() {
        this.appointments = new ArrayList<Appointment>();
    }

    // Validations

    /**
     * Valida un appuntamento prima di aggiungerlo alla collezione.
     * @param appointment non null
     */
    private void validate(Appointment appointment) {
        Objects.requireNonNull(appointment, "L'appuntamento non può essere null");
    }

    // Getters

    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }

    // Utilities

    public void addAppointment(Appointment appointment) {
        validate(appointment);
        this.appointments.add(appointment);
    }

    // Research

    /**
     * Trova tutti gli appuntamenti associati a un paziente specifico.
     * @param patientId non null, deve essere un ID valido di un paziente
     * @return lista di appuntamenti associati al paziente, può essere vuota se non ci sono appuntamenti
     */
    public List<Appointment> findByPatientId(String patientId) {
        List<Appointment> result = new ArrayList<Appointment>();
        for (Appointment appointment : appointments) {
            if (appointment.getPatientId().equals(patientId)) {
                result.add(appointment);
            }
        }
        return result;
    }

    /**
     * Trova tutti gli appuntamenti associati a un professionista sanitario specifico.
     * @param healthcareProfessionalId non null, deve essere un ID valido di un membro dello staff sanitario
     * @return lista di appuntamenti associati al professionista sanitario, può essere vuota se non ci sono appuntamenti
     */
    public List<Appointment> findByHealthcareProfessionalId(String healthcareProfessionalId) {
        List<Appointment> result = new ArrayList<Appointment>();
        for (Appointment appointment : appointments) {
            if (appointment.getHealthcareProfessional().getId().equals(healthcareProfessionalId)) {
                result.add(appointment);
            }
        }
        return result;
    }

}
