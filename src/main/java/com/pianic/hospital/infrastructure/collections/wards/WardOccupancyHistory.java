package com.pianic.hospital.infrastructure.collections.wards;

public class WardOccupancyHistory {
    private final WardOccupancyRegistry occupancyRegistry;

    public WardOccupancyHistory(WardOccupancyRegistry occupancyRegistry) {
        this.occupancyRegistry = occupancyRegistry;
    }

    public WardOccupancyRegistry getOccupancyRegistry() {
        return occupancyRegistry;
    }
}
