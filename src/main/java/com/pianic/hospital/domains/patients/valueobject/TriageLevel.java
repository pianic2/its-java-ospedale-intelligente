package com.pianic.hospital.domains.patients.valueobject;

public enum TriageLevel {
    RED(1),
    ORANGE(2),
    YELLOW(3),
    GREEN(4),
    BLUE(5),
    NOT_ASSIGNED(6);
    ;

    private final int priority;

    TriageLevel(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
