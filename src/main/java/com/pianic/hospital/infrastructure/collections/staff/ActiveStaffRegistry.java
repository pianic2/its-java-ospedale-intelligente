package com.pianic.hospital.infrastructure.collections.staff;

import java.util.concurrent.ConcurrentHashMap;

import com.pianic.hospital.domains.staff.model.Doctor;
import com.pianic.hospital.domains.staff.model.Nurse;
import com.pianic.hospital.domains.staff.model.HSWorker;
import com.pianic.hospital.domains.staff.model.StaffMember;

import com.pianic.hospital.shared.ids.StaffMemberId;

/**
 * Registry per tenere traccia dei membri dello staff attivi all'interno dell'ospedale.
 * 
 * Un membro dello staff è considerato attivo se è presente in questo registro. Questo può essere utilizzato per:
 * - monitorare chi è attualmente in servizio
 */
public class ActiveStaffRegistry {
    private final ConcurrentHashMap<StaffMember, Boolean> activeStaff;

    // Constructor

    public ActiveStaffRegistry() {
        this.activeStaff = new ConcurrentHashMap<>();
    }

    // Validations

    // Getters

    public ConcurrentHashMap<StaffMember, Boolean> getActiveStaff() {
        return new ConcurrentHashMap<>(activeStaff);
    }

    public int getActiveStaffCount() {
        return activeStaff.size();
    }

    public int getActiveDoctorCount() {
        return (int) activeStaff.keySet().stream()
                .filter(staffMember -> staffMember instanceof Doctor)
                .count();
    }

    public int getActiveNurseCount() {
        return (int) activeStaff.keySet().stream()
                .filter(staffMember -> staffMember instanceof Nurse)
                .count();
    }

    public int getActiveHSWorkerCount() {
        return (int) activeStaff.keySet().stream()
                .filter(staffMember -> staffMember instanceof HSWorker)
                .count();
    }

    // Setter

    public void checkIn(StaffMember staffMember) {
        activeStaff.put(staffMember, Boolean.TRUE);
    }

    public void checkOut(StaffMember staffMember) {
        activeStaff.remove(staffMember);
    }

    // Utilities

    public boolean isActive(StaffMember staffMember) {
        return activeStaff.containsKey(staffMember);
    }

    // Research

    public StaffMember findStaffMemberById(StaffMemberId staffId) {
        return activeStaff.keySet().stream()
                .filter(s -> s.getId().equals(staffId))
                .findFirst()
                .orElse(null);
    }
}
