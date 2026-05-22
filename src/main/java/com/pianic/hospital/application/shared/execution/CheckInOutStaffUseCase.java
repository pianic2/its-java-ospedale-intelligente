package com.pianic.hospital.application.shared.execution;

import com.pianic.hospital.application.shared.commands.CheckInStaffCommand;
import com.pianic.hospital.application.shared.commands.CheckOutStaffCommand;
import com.pianic.hospital.application.shared.result.CheckInStaffResult;
import com.pianic.hospital.application.shared.result.CheckOutStaffResult;
import com.pianic.hospital.application.shared.result.ErrorResult;
import com.pianic.hospital.domains.staff.model.StaffMember;
import com.pianic.hospital.infrastructure.collections.staff.ActiveStaffRegistry;
import com.pianic.hospital.shared.statuscodes.StatusCode;

/**
 * Use case per gestire il check-in o il check-out dei membri dello staff all'interno
 * dell'ospedale.
 * Questo use case si occupa di registrare l'uscita di un membro dello staff e
 * di aggiornarne lo stato all'interno del sistema.
 */
public class CheckInOutStaffUseCase {

    private final ActiveStaffRegistry registry;

    // Constructor

    public CheckInOutStaffUseCase(ActiveStaffRegistry registry) {
        this.registry = registry;
    }

    // Public API
    public CheckInStaffResult execute(CheckInStaffCommand command) {
        // Logic to retrieve staff member by ID and perform check-out
        StaffMember staffMember = registry.findStaffMemberById(command.staffId());
        if (staffMember == null) {
            return new CheckInStaffResult(staffMember, StatusCode.STAFF_MEMBER_NOT_FOUND);
        }
        registry.checkIn(staffMember);

        return new CheckInStaffResult(staffMember, StatusCode.SUCCESS);
    }

    public CheckOutStaffResult execute(CheckOutStaffCommand command) {
        // Logic to retrieve staff member by ID and perform check-out
        StaffMember staffMember = registry.findStaffMemberById(command.staffId());
        if (staffMember == null) {
            return new CheckOutStaffResult(staffMember, StatusCode.STAFF_MEMBER_NOT_FOUND);
        }
        registry.checkOut(staffMember);

        return new CheckOutStaffResult(staffMember, StatusCode.SUCCESS);
    }
}