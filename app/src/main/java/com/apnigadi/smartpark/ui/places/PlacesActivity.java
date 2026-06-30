package com.apnigadi.smartpark.ui.places;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.apnigadi.smartpark.R;
import com.apnigadi.smartpark.data.model.Place;
import com.apnigadi.smartpark.data.model.PlaceCategory;

import java.util.ArrayList;
import java.util.List;

public class PlacesActivity extends AppCompatActivity {

    private RecyclerView placesRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places);

        placesRecyclerView = findViewById(R.id.placesRecyclerView);

        placesRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        List<Place> places = new ArrayList<>();

        places.add(new Place("1","Phoenix Mall",PlaceCategory.MALL,"Velachery",100,52));
        places.add(new Place("2","Apollo Hospital",PlaceCategory.HOSPITAL,"Chennai",80,20));
        places.add(new Place("3","Marina Restaurant",PlaceCategory.RESTAURANT,"Marina",40,15));
        places.add(new Place("4","Chennai Airport",PlaceCategory.AIRPORT,"Airport",120,75));
        places.add(new Place("5","PVR Cinema",PlaceCategory.CINEMA,"Vadapalani",60,18));
        places.add(new Place("6","Grand Hotel",PlaceCategory.HOTEL,"T Nagar",70,32));
        places.add(new Place("7","Express Avenue Mall",PlaceCategory.MALL,"Royapettah",100,48));
        places.add(new Place("8","Forum Mall",PlaceCategory.MALL,"Vadapalani",90,33));
        places.add(new Place("9","MIOT Hospital",PlaceCategory.HOSPITAL,"Manapakkam",70,25));
        places.add(new Place("10","SRM Hospital",PlaceCategory.HOSPITAL,"Potheri",80,40));
        places.add(new Place("11","Barbeque Nation",PlaceCategory.RESTAURANT,"T Nagar",50,18));
        places.add(new Place("12","Palmshore Restaurant",PlaceCategory.RESTAURANT,"Velachery",45,10));
        places.add(new Place("13","Leela Palace Hotel",PlaceCategory.HOTEL,"MRC Nagar",90,55));
        places.add(new Place("14","ITC Grand Chola",PlaceCategory.HOTEL,"Guindy",120,80));
        places.add(new Place("15","INOX Cinema",PlaceCategory.CINEMA,"Phoenix Mall",60,24));

        PlaceAdapter adapter = new PlaceAdapter(places);

        placesRecyclerView.setAdapter(adapter);
    }
}