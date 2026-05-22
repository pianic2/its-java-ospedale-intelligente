package com.pianic.hospital.domains.wards.model;

import java.util.List;
import java.util.Objects;

import com.pianic.hospital.domains.staff.model.StaffMember;

import java.util.ArrayList;

public class Ward {
    private final String name;

    private final List<Bed> beds = new ArrayList<>();

    private final List<StaffMember> assignedStaffMembers = new ArrayList<>();

    // Constructor

    public Ward(String name) {
        this.name = name;
    }

    // Getters

    public String getName() {
        return name;
    }

    public List<Bed> getBeds() {
        return List.copyOf(beds);
    }

    public List<StaffMember> getAssignedStaffMembers() {
        return List.copyOf(assignedStaffMembers);
    }

    // Setters
    public void addBed() {
        beds.add(new Bed(beds.size() + 1));
    }

    /**
     * Aggiunge un numero specificato di letti al reparto.
     * 
     * @param numberOfBeds il numero di letti da aggiungere
     */
    public void addAllBeds(int numberOfBeds) {
        for (int i = 0; i < numberOfBeds; i++) {
            addBed();
        }
    }

    public void removeBed(Bed bed) {
        beds.remove(bed);
    }

    public void addStaffMember(StaffMember staffMember) {
        assignedStaffMembers.add(staffMember);
    }

    public void removeStaffMember(StaffMember staffMember) {
        assignedStaffMembers.remove(staffMember);
    }

    // Utilities

    public boolean hasAvailableBed(Bed bed) {
        return beds.contains(bed) && !bed.isOccupied();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Ward other = (Ward) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
