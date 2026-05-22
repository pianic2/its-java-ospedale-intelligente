package com.pianic.hospital.application.shared.commands;

import com.pianic.hospital.shared.ids.StaffMemberId;

/**
 * Command per eseguire il check-in di un membro dello staff all'interno dell'ospedale.
 * Contiene l'ID del membro dello staff da registrare.
 */
public record CheckInStaffCommand(
        StaffMemberId staffId
) {}