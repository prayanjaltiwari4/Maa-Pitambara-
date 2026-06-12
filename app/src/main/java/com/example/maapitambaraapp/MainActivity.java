package com.example.maapitambaraapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Optional: Initialize tour packages if needed later
        ArrayList<TourPackage> packages = new ArrayList<>();
        packages.add(new TourPackage("Char Dham Yatra", "Uttarakhand", "₹24,999"));
        packages.add(new TourPackage("Goa Beach Tour", "Goa", "₹14,999"));
        packages.add(new TourPackage("Kashmir Paradise", "Kashmir", "₹29,999"));
        packages.add(new TourPackage("Ayodhya Darshan", "Ayodhya", "₹5,999"));

        Button btnGoToBooking = findViewById(R.id.btnGoToBooking);
        if (btnGoToBooking != null) {
            btnGoToBooking.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, BookingActivity.class);
                startActivity(intent);
            });
        }

        Button btnGoToTracking = findViewById(R.id.btnGoToTracking);
        if (btnGoToTracking != null) {
            btnGoToTracking.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, TrackingActivity.class);
                startActivity(intent);
            });
        }

        Button btnGoToReviews = findViewById(R.id.btnGoToReviews);
        if (btnGoToReviews != null) {
            btnGoToReviews.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ReviewsActivity.class);
                startActivity(intent);
            });
        }

        Button btnGoToCatalogue = findViewById(R.id.btnGoToCatalogue);
        if (btnGoToCatalogue != null) {
            btnGoToCatalogue.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, CatalogueActivity.class);
                startActivity(intent);
            });
        }
    }
}
