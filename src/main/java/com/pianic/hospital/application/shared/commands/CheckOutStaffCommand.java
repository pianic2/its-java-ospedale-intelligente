package com.pianic.hospital.application.shared.commands;

import com.pianic.hospital.shared.ids.StaffMemberId;

public record CheckOutStaffCommand(
        StaffMemberId staffId
) {

}
