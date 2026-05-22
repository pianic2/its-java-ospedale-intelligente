package com.pianic.hospital.domains.pharmacy.valueobject;

public enum DrugMisureUnit {
    GRAMS("grams"),
    LITRES("litres"),
    TABLETS("tablets"),
    CAPSULES("capsules"),
    MILLIGRAMS("milligrams"),
    MICROGRAMS("micrograms"),
    UNITS("units")
    ;

    private final String unit;

    DrugMisureUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
}
