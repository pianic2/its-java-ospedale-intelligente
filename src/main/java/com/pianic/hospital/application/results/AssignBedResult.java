package com.pianic.hospital.application.results;

import com.pianic.hospital.domains.wards.model.BedAssignment;
import com.pianic.hospital.shared.statuscodes.StatusCode;

public record AssignBedResult (
    BedAssignment assignment,
    StatusCode status
) {
}
