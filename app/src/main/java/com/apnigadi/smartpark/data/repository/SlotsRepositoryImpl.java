package com.apnigadi.smartpark.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.apnigadi.smartpark.data.model.ParkingSlot;
import com.apnigadi.smartpark.data.model.SlotStatus;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import java.util.ArrayList;
import java.util.List;

public class SlotsRepositoryImpl implements SlotsRepository {

    private final FirebaseFirestore firestore;
    private final MutableLiveData<List<ParkingSlot>> slotsLiveData = new MutableLiveData<>();
    private ListenerRegistration listenerRegistration;

    public SlotsRepositoryImpl(FirebaseFirestore firestore) {
        this.firestore = firestore;
        startListener();
    }

    private void startListener() {
        if (listenerRegistration != null) {
            listenerRegistration.remove();
        }
        listenerRegistration = firestore.collection("slots")
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        return;
                    }
                    if (value != null) {
                        List<ParkingSlot> list = new ArrayList<>();
                        for (DocumentSnapshot doc : value.getDocuments()) {
                            ParkingSlot slot = doc.toObject(ParkingSlot.class);
                            if (slot != null) {
                                list.add(slot);
                            }
                        }
                        slotsLiveData.postValue(list);
                    }
                });
    }

    @Override
    public LiveData<List<ParkingSlot>> getAllSlots() {
        return slotsLiveData;
    }

    @Override
    public Task<Void> createDefaultSlots() {
        List<Task<Void>> tasks = new ArrayList<>();
        String[] prefixes = {"A", "B"};
        for (String prefix : prefixes) {
            for (int i = 1; i <= 5; i++) {
                String id = prefix + i;
                ParkingSlot slot = new ParkingSlot(id, id, SlotStatus.AVAILABLE, "", 0);
                tasks.add(firestore.collection("slots").document(id).set(slot));
            }
        }
        return Tasks.whenAll(tasks);
    }

    @Override
    public Task<Void> updateSlotStatus(String slotId, String status) {
        return firestore.collection("slots").document(slotId)
                .update("status", status, "lastUpdated", System.currentTimeMillis());
    }

    @Override
    public Task<ParkingSlot> getSlot(String slotId) {
        return firestore.collection("slots").document(slotId).get()
                .continueWith(task -> {
                    if (!task.isSuccessful()) {
                        if (task.getException() != null) {
                            throw task.getException();
                        }
                        throw new Exception("Failed to retrieve slot details.");
                    }
                    DocumentSnapshot doc = task.getResult();
                    if (doc != null && doc.exists()) {
                        ParkingSlot slot = doc.toObject(ParkingSlot.class);
                        if (slot != null) {
                            return slot;
                        }
                    }
                    throw new Exception("Slot not found.");
                });
    }
}
