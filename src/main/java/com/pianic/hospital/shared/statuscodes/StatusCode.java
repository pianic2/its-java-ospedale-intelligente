package com.pianic.hospital.shared.statuscodes;

public enum StatusCode {
    // Successo
    SUCCESS(200, "Operazione completata con successo"),
    
    // Staff
    STAFF_MEMBER_NOT_FOUND(404, "Membro dello staff non trovato"),

    // Ward
    WARD_NOT_FOUND(404, "Reparto non trovato"),
    BED_NOT_FOUND(404, "Letto non trovato");

    private final int code;
    private final String message;

    StatusCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
