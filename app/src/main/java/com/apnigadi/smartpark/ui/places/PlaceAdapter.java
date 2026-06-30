package com.apnigadi.smartpark.ui.places;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.apnigadi.smartpark.R;
import com.apnigadi.smartpark.data.model.Place;

import java.util.List;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder> {

    private final List<Place> places;

    public PlaceAdapter(List<Place> places) {
        this.places = places;
    }

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_place, parent, false);

        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {

        Place place = places.get(position);

        holder.placeNameText.setText(place.getPlaceName());

        holder.categoryText.setText(
                "Category: " + place.getCategory()
        );

        holder.availableSlotsText.setText(
                "Available Slots: "
                        + place.getAvailableSlots()
                        + "/"
                        + place.getTotalSlots()
        );

        holder.itemView.setOnClickListener(v -> {

            android.content.Intent intent =
                    new android.content.Intent(
                            v.getContext(),
                            com.apnigadi.smartpark.ui.parkingslots.SlotsActivity.class
                    );

            v.getContext().startActivity(intent);
        });
    }
    @Override
    public int getItemCount() {
        return places.size();
    }

    static class PlaceViewHolder extends RecyclerView.ViewHolder {

        TextView placeNameText;
        TextView categoryText;
        TextView availableSlotsText;

        public PlaceViewHolder(@NonNull View itemView) {
            super(itemView);

            placeNameText =
                    itemView.findViewById(R.id.placeNameText);

            categoryText =
                    itemView.findViewById(R.id.categoryText);

            availableSlotsText =
                    itemView.findViewById(R.id.availableSlotsText);
        }
    }
}