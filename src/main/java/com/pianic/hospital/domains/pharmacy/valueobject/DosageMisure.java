package com.pianic.hospital.domains.pharmacy.valueobject;

public enum DosageMisure {
    KILOGRAM("kg"),
    GRAM("g"),
    MILLIGRAM("mg"),

    LITERS("l"),
    DECILITERS("dl"),
    CENTILITERS("cl"),
    MILLILITER("ml"),

    UNITS("units");

    private final String unit;

    DosageMisure(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }

    /**
     * Accetta un separatore e restituisce tutti le unità di misura come stringa.
     * @param separator Accettati spazio ` `, virgola `,`, 
     * @return String con tutte le unità di misura separate dal carattere specificato
     */
    public static String parteString(char separator) {
        if (!" |,-:".contains(String.valueOf(separator))) {
            throw new IllegalArgumentException("Separator must be a valid character (space, comma, dash, colon)");
        }
        StringBuilder sb = new StringBuilder();
        for (DosageMisure dm : DosageMisure.values()) {
            sb.append(dm.getUnit()).append(separator);
        }
        sb.setLength(sb.length() - 1); // Rimuove l'ultimo separatore
        return sb.toString();
    }
}
