package com.example.maapitambaraapp;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import org.json.JSONObject;
import java.util.Calendar;
import java.util.Locale;

public class BookingActivity extends AppCompatActivity implements PaymentResultListener {

    private Button btnTravelDate, btnReturnDate, btnTravelTime;
    private EditText etName, etPhone, etDestination;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        Checkout.preload(getApplicationContext());

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etDestination = findViewById(R.id.etDestination);
        Button btnBook = findViewById(R.id.btnBook);
        Button btnWhatsapp = findViewById(R.id.btnWhatsapp);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnLocation = findViewById(R.id.btnLocation);
        btnTravelDate = findViewById(R.id.btnTravelDate);
        btnReturnDate = findViewById(R.id.btnReturnDate);
        btnTravelTime = findViewById(R.id.btnTravelTime);

        // Date selection logic
        if (btnTravelDate != null) {
            btnTravelDate.setOnClickListener(v -> showDatePicker(btnTravelDate));
        }
        if (btnReturnDate != null) {
            btnReturnDate.setOnClickListener(v -> showDatePicker(btnReturnDate));
        }
        if (btnTravelTime != null) {
            btnTravelTime.setOnClickListener(v -> showTimePicker(btnTravelTime));
        }

        // WhatsApp booking logic
        if (btnBook != null) {
            btnBook.setOnClickListener(v -> {
                startPayment();
            });
        }

        if (btnWhatsapp != null) {
            btnWhatsapp.setOnClickListener(v -> {
                String url = "https://wa.me/919120171177?text=Hello Maa Pitambara Enterprises, I want to book a trip";
                openUrl(url);
            });
        }

        if (btnCall != null) {
            btnCall.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:+919120171177"));
                startActivity(intent);
            });
        }

        if (btnLocation != null) {
            btnLocation.setOnClickListener(v -> {
                String uri = "google.navigation:q=23.2599,77.4126";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                intent.setPackage("com.google.android.apps.maps");
                try {
                    startActivity(intent);
                } catch (Exception e) {
                    // Fallback to browser if maps app not installed
                    openUrl("https://maps.app.goo.gl/5fRNomHMqTEVYt2P9?g_st=ac");
                }
            });
        }
    }

    private void startPayment() {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_YOUR_KEY_ID"); // Replace with your actual key

        try {
            JSONObject options = new JSONObject();
            options.put("name", "Maa Pitambara Enterprises");
            options.put("description", "Trip Booking");
            options.put("currency", "INR");
            options.put("amount", "50000"); // amount in paise (e.g. 500.00)

            checkout.open(this, options);
        } catch (Exception e) {
            Log.e("Razorpay", "Error in starting Razorpay Checkout", e);
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentID) {
        Toast.makeText(this, "Payment Successful: " + razorpayPaymentID, Toast.LENGTH_SHORT).show();
        sendBookingDetails();
        scheduleReminder();
    }

    @Override
    public void onPaymentError(int code, String response) {
        Toast.makeText(this, "Payment Failed: " + response, Toast.LENGTH_SHORT).show();
    }

    private void sendBookingDetails() {
        String name = etName != null ? etName.getText().toString() : "";
        String phone = etPhone != null ? etPhone.getText().toString() : "";
        String destination = etDestination != null ? etDestination.getText().toString() : "";
        String travelDate = btnTravelDate != null ? btnTravelDate.getText().toString() : "";
        String travelTime = btnTravelTime != null ? btnTravelTime.getText().toString() : "";

        String message = "Booking Confirmed!\nName: " + name + "\nDestination: " + destination + 
                "\nDate: " + travelDate + "\nTime: " + travelTime + "\nPhone: " + phone;
        
        // Send WhatsApp notification
        String url = "https://wa.me/919120171177?text=" + Uri.encode(message);
        openUrl(url);

        // Email Intent (Example)
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.fromParts("mailto", "maapitambaraenterprises@gmail.com", null));
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "New Booking Confirmation");
        emailIntent.putExtra(Intent.EXTRA_TEXT, message);
        startActivity(Intent.createChooser(emailIntent, "Send Confirmation Email"));
    }

    private void scheduleReminder() {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, ReminderReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        // Schedule for 24 hours later as a placeholder
        long triggerTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000);
        try {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        } catch (SecurityException e) {
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        }
    }

    private void showDatePicker(Button button) {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(
                BookingActivity.this,
                (view, year, month, day) -> {
                    button.setText(day + "/" + (month + 1) + "/" + year);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void showTimePicker(Button button) {
        Calendar c = Calendar.getInstance();
        TimePickerDialog dialog = new TimePickerDialog(
                BookingActivity.this,
                (view, hourOfDay, minute) -> {
                    button.setText(String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute));
                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true);
        dialog.show();
    }

    private void openUrl(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            // Handle cases where no app can handle the intent
        }
    }
}
