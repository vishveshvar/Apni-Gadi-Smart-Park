package com.apnigadi.smartpark.data.model;

public class ParkingSlot {
    private String slotId;
    private String slotName;
    private String status;
    private String reservedBy;
    private long lastUpdated;

    // Default empty constructor required for Firebase Firestore serialization
    public ParkingSlot() {
    }

    public ParkingSlot(String slotId, String slotName, String status, String reservedBy, long lastUpdated) {
        this.slotId = slotId;
        this.slotName = slotName;
        this.status = status;
        this.reservedBy = reservedBy;
        this.lastUpdated = lastUpdated;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public String getSlotName() {
        return slotName;
    }

    public void setSlotName(String slotName) {
        this.slotName = slotName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(String reservedBy) {
        this.reservedBy = reservedBy;
    }

    public long getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(long lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    // Helper methods
    public boolean isAvailable() {
        return SlotStatus.AVAILABLE.equalsIgnoreCase(status);
    }

    public boolean isReserved() {
        return SlotStatus.RESERVED.equalsIgnoreCase(status);
    }

    public boolean isMaintenance() {
        return SlotStatus.MAINTENANCE.equalsIgnoreCase(status);
    }
}
