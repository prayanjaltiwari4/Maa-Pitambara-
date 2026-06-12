package com.example.maapitambaraapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.ViewHolder> {

    private final List<Vehicle> vehicleList;
    private final Context context;

    public VehicleAdapter(List<Vehicle> vehicleList, Context context) {
        this.vehicleList = vehicleList;
        this.context = context;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageView image;
        public final TextView name;
        public final TextView desc;
        public final TextView price;
        public final TextView oldPrice;
        public final Button bookBtn;

        public ViewHolder(View view) {
            super(view);
            image = view.findViewById(R.id.carImage);
            name = view.findViewById(R.id.carName);
            desc = view.findViewById(R.id.carDesc);
            price = view.findViewById(R.id.newPrice);
            oldPrice = view.findViewById(R.id.oldPrice);
            bookBtn = view.findViewById(R.id.btnBook);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vehicle, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Vehicle vehicle = vehicleList.get(position);

        holder.image.setImageResource(vehicle.getImage());
        holder.name.setText(vehicle.getName());
        holder.desc.setText(vehicle.getDescription());
        holder.price.setText(vehicle.getPrice());
        
        if (holder.oldPrice != null) {
            holder.oldPrice.setText(vehicle.getOldPrice());
            holder.oldPrice.setPaintFlags(holder.oldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        holder.bookBtn.setOnClickListener(v -> {
            String whatsappNumber = "919120171177";

            String message = "Hello,\n\n" +
                    "I want to book:\n\n" +
                    "Vehicle: " + vehicle.getName() + "\n" +
                    "Package: " + vehicle.getDescription() + "\n" +
                    "Price: " + vehicle.getPrice() + "\n\n" +
                    "--- Booking Details ---\n" +
                    "Name: \n" +
                    "Mobile Number: \n" +
                    "Pickup Date: \n" +
                    "Pickup Time: \n" +
                    "Pickup Location: \n" +
                    "Drop Location: \n" +
                    "Vehicle Selected: " + vehicle.getName() + "\n\n" +
                    "Please share booking details.";

            String url = "https://wa.me/" + whatsappNumber + "?text=" + Uri.encode(message);

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return vehicleList.size();
    }
}
