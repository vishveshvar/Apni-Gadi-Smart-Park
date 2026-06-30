package com.apnigadi.smartpark.ui.parkingslots;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.apnigadi.smartpark.R;
import com.apnigadi.smartpark.data.model.ParkingSlot;
import com.apnigadi.smartpark.data.model.SlotStatus;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class SlotAdapter extends RecyclerView.Adapter<SlotAdapter.SlotViewHolder> {

    public interface OnSlotClickListener {
        void onSlotClick(ParkingSlot slot);
    }

    private List<ParkingSlot> slots = new ArrayList<>();
    private final OnSlotClickListener listener;

    public SlotAdapter(OnSlotClickListener listener) {
        this.listener = listener;
    }

    public void setSlots(List<ParkingSlot> slots) {
        this.slots = slots;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SlotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_slot, parent, false);

        return new SlotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlotViewHolder holder, int position) {

        ParkingSlot slot = slots.get(position);

        holder.slotName.setText(slot.getSlotName());
        holder.slotStatus.setText(slot.getStatus());

        if (SlotStatus.AVAILABLE.equals(slot.getStatus())) {

            holder.cardView.setCardBackgroundColor(
                    Color.parseColor("#C8E6C9")
            );

        } else {

            holder.cardView.setCardBackgroundColor(
                    Color.parseColor("#FFCDD2")
            );

        }

        holder.itemView.setOnClickListener(v -> {

            if (listener != null) {
                listener.onSlotClick(slot);
            }

        });
    }

    @Override
    public int getItemCount() {
        return slots.size();
    }

    static class SlotViewHolder extends RecyclerView.ViewHolder {

        MaterialCardView cardView;
        TextView slotName;
        TextView slotStatus;

        public SlotViewHolder(@NonNull View itemView) {
            super(itemView);

            cardView = (MaterialCardView) itemView;

            slotName = itemView.findViewById(R.id.txtSlotName);
            slotStatus = itemView.findViewById(R.id.txtStatus);
        }
    }
}