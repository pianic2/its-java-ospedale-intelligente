package com.pianic.hospital.shared.ids;

import java.util.UUID;

public abstract class Id {
    
    private final UUID id;

    public Id() {
        this.id = UUID.randomUUID();
    }
    
    public UUID getId() {
        return id;
    }

    public boolean isEmpty() {
        return this.getId() == null;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Id other = (Id) obj;
        return id.equals(other.id);
    }
}
