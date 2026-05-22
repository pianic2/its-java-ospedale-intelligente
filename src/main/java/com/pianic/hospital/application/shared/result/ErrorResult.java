package com.pianic.hospital.application.shared.result;

import com.pianic.hospital.shared.statuscodes.StatusCode;

/**
 * Result di un'operazione che ha generato un errore all'interno dell'ospedale.
 * Contiene lo stato dell'operazione.
 */
public record ErrorResult(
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
