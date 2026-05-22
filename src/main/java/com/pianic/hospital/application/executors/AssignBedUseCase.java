package com.pianic.hospital.application.executors;

import com.pianic.hospital.application.commands.AssignBedCommand;
import com.pianic.hospital.application.results.AssignBedResult;
import com.pianic.hospital.domains.wards.model.BedAssignment;
import com.pianic.hospital.infrastructure.collections.wards.WardOccupancyRegistry;
import com.pianic.hospital.shared.statuscodes.StatusCode;

/**
 * Assegna un letto a un paziente in base alla disponibilità dei reparti.
 */
public class AssignBedUseCase {
    private final WardOccupancyRegistry registry;

    public AssignBedUseCase(WardOccupancyRegistry registry) {
        this.registry = registry;
    }

    public AssignBedResult execute(AssignBedCommand command) {
        var patientId = command.patientId();
        var bedId = command.bedId();

        BedAssignment bedAssignment = registry.assignBedToPatient(patientId, bedId);
        
        return new AssignBedResult(
            bedAssignment,
            StatusCode.SUCCESS
        );
    }
}
