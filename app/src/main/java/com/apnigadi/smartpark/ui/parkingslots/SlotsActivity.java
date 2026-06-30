package com.apnigadi.smartpark.ui.parkingslots;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.apnigadi.smartpark.R;
import com.apnigadi.smartpark.data.model.ParkingSlot;
import com.apnigadi.smartpark.data.model.SlotStatus;
import com.apnigadi.smartpark.ui.booking.BookingActivity;

import java.util.ArrayList;
import java.util.List;

public class SlotsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slots);

        recyclerView = findViewById(R.id.slotsRecyclerView);

        recyclerView.setLayoutManager(
                new GridLayoutManager(this, 4)
        );

        List<ParkingSlot> slots = new ArrayList<>();

        for (int i = 1; i <= 25; i++) {

            slots.add(
                    new ParkingSlot(
                            "A" + i,
                            "A" + i,
                            i % 3 == 0 ?
                                    SlotStatus.RESERVED :
                                    SlotStatus.AVAILABLE,
                            "",
                            System.currentTimeMillis()
                    )
            );
        }

        for (int i = 1; i <= 25; i++) {

            slots.add(
                    new ParkingSlot(
                            "B" + i,
                            "B" + i,
                            i % 4 == 0 ?
                                    SlotStatus.RESERVED :
                                    SlotStatus.AVAILABLE,
                            "",
                            System.currentTimeMillis()
                    )
            );
        }

        SlotAdapter adapter = new SlotAdapter(slot -> {

            Intent intent =
                    new Intent(
                            SlotsActivity.this,
                            BookingActivity.class
                    );

            intent.putExtra(
                    "slotName",
                    slot.getSlotName()
            );

            startActivity(intent);

        });

        adapter.setSlots(slots);

        recyclerView.setAdapter(adapter);
    }
}