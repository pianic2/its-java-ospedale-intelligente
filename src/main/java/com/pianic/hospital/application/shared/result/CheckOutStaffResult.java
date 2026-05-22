package com.pianic.hospital.application.shared.result;

import com.pianic.hospital.domains.staff.model.StaffMember;
import com.pianic.hospital.shared.statuscodes.StatusCode;

/**
 * Result del check-out di un membro dello staff all'interno dell'ospedale.
 * Contiene il membro dello staff registrato e lo stato dell'operazione.
 */
public record CheckOutStaffResult(
    StaffMember staffMember,
    StatusCode status
) {
    public StatusCode status() {
        return status;
    }

    public int code() {
        return status.getCode();
    }

    public String message() {
        return status.getMessage();
    }
}
