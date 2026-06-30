package com.apnigadi.smartpark.ui.booking;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.apnigadi.smartpark.R;

public class BookingActivity extends AppCompatActivity {

    private TextView txtSlot;
    private TextView txtSummary;

    private EditText etVehicleNo;
    private EditText etMobile;
    private EditText etDate;
    private EditText etTime;

    private Spinner spDuration;

    private CheckBox cbEv;

    private RadioButton rbCar;
    private RadioButton rbBike;

    private RadioButton rbStandard;
    private RadioButton rbPremium;

    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        txtSlot = findViewById(R.id.txtSlot);
        txtSummary = findViewById(R.id.txtSummary);

        etVehicleNo = findViewById(R.id.etVehicleNo);
        etMobile = findViewById(R.id.etMobile);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);

        spDuration = findViewById(R.id.spDuration);

        cbEv = findViewById(R.id.cbEv);

        rbCar = findViewById(R.id.rbCar);
        rbBike = findViewById(R.id.rbBike);

        rbStandard = findViewById(R.id.rbStandard);
        rbPremium = findViewById(R.id.rbPremium);

        btnConfirm = findViewById(R.id.btnConfirm);

        String tempSlot = getIntent().getStringExtra("slotName");
        final String slotName = tempSlot == null ? "Unknown" : tempSlot;

        txtSlot.setText("🅿 Selected Slot : " + slotName);

        String[] durations = {
                "1 Hour",
                "2 Hours",
                "4 Hours",
                "6 Hours",
                "12 Hours",
                "24 Hours"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        durations
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spDuration.setAdapter(adapter);

        btnConfirm.setOnClickListener(v -> {

            if (etVehicleNo.getText().toString().trim().isEmpty()) {
                etVehicleNo.setError("Enter Vehicle Number");
                return;
            }

            if (etMobile.getText().toString().trim().isEmpty()) {
                etMobile.setError("Enter Mobile Number");
                return;
            }

            if (etDate.getText().toString().trim().isEmpty()) {
                etDate.setError("Select Date");
                return;
            }

            if (etTime.getText().toString().trim().isEmpty()) {
                etTime.setError("Select Time");
                return;
            }

            String vehicleType;

            if (rbCar.isChecked()) {
                vehicleType = "Car 🚗";
            } else {
                vehicleType = "Bike 🏍";
            }

            int fee;

            if (rbCar.isChecked()) {
                fee = 100;
            } else {
                fee = 50;
            }

            if (cbEv.isChecked()) {
                fee += 50;
            }

            if (rbPremium.isChecked()) {
                fee += 30;
            }

            String summary =
                    "📋 Booking Summary\n\n" +
                            "Slot : " + slotName +
                            "\nVehicle : " + vehicleType +
                            "\nVehicle No : " + etVehicleNo.getText().toString() +
                            "\nMobile : " + etMobile.getText().toString() +
                            "\nDate : " + etDate.getText().toString() +
                            "\nTime : " + etTime.getText().toString() +
                            "\nDuration : " + spDuration.getSelectedItem().toString() +
                            "\nSecurity : " +
                            (rbPremium.isChecked() ? "Premium" : "Standard") +
                            "\nEV Charging : " +
                            (cbEv.isChecked() ? "Yes ⚡" : "No") +
                            "\nStatus : ACTIVE ✅" +
                            "\nTotal Fee : ₹" + fee;

            txtSummary.setText(summary);

            // Save booking for Dashboard
            SharedPreferences pref =
                    getSharedPreferences("booking", MODE_PRIVATE);

            pref.edit()
                    .putBoolean("active", true)
                    .putString("slot", slotName)
                    .putString("vehicle", vehicleType)
                    .putString("vehicleNo", etVehicleNo.getText().toString())
                    .putString("mobile", etMobile.getText().toString())
                    .putString("date", etDate.getText().toString())
                    .putString("time", etTime.getText().toString())
                    .putString("duration", spDuration.getSelectedItem().toString())
                    .putString("security",
                            rbPremium.isChecked() ? "Premium" : "Standard")
                    .putBoolean("ev", cbEv.isChecked())
                    .putInt("fee", fee)
                    .apply();

            Toast.makeText(
                    BookingActivity.this,
                    "Booking Confirmed Successfully ✅",
                    Toast.LENGTH_LONG
            ).show();

            finish();
        });
    }
}