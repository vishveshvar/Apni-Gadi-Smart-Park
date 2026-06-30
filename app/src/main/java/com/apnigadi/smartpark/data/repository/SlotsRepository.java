package com.apnigadi.smartpark.data.repository;

import androidx.lifecycle.LiveData;
import com.apnigadi.smartpark.data.model.ParkingSlot;
import com.google.android.gms.tasks.Task;
import java.util.List;

public interface SlotsRepository {
    LiveData<List<ParkingSlot>> getAllSlots();
    Task<Void> createDefaultSlots();
    Task<Void> updateSlotStatus(String slotId, String status);
    Task<ParkingSlot> getSlot(String slotId);
}
