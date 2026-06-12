package com.example.maapitambaraapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CatalogueActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogue);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        List<Vehicle> vehicles = new ArrayList<>();
        
        // Comprehensive list of vehicles from your catalogue
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "BMW 520D", "Wedding & VIP Use", "₹44,000", "₹45,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "AUDI A6", "Wedding & VIP Use", "₹27,000", "₹28,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "DEFENDER 2025", "Wedding & VIP Use", "₹74,000", "₹75,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "INNOVA CRYSTA 2025", "250 km journey in a day", "₹17,000", "₹18,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "KIA CARENS 2025", "250 km journey in a day", "₹14,500", "₹15,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "ERTIGA 2025 MODEL", "250 km journey in a day", "₹13,000", "₹14,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "DZIRE 2026 MODEL", "250 km journey in a day", "₹11,000", "₹12,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "HONDA CITY 2024", "Local & Outstation Point-to-Point", "₹9,400", "₹9,500"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "XCENT", "Economy Travel", "₹10,000", "₹12,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "12 Seater Luxury Maharaja", "Only in VIP uses", "₹4,500", "₹5,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "16+1 Seater Urbania", "Minimum 250 km journey", "₹35,000", "₹40,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "26 SEATER TRAVELLER", "Group Tour", "₹32,000", "₹34,000"));
        vehicles.add(new Vehicle(R.mipmap.ic_launcher, "45 SEATER BUS", "Package Base Trip", "₹11,500", "₹12,000"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new VehicleAdapter(vehicles, this));
    }
}
