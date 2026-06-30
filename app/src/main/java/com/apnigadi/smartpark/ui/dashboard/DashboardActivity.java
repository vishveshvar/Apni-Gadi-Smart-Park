package com.apnigadi.smartpark.ui.dashboard;

import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.apnigadi.smartpark.R;
import com.apnigadi.smartpark.SmartParkApplication;
import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.databinding.ActivityDashboardBinding;
import com.apnigadi.smartpark.ui.auth.LoginActivity;
import com.apnigadi.smartpark.ui.base.BaseActivity;
import com.apnigadi.smartpark.ui.places.PlacesActivity;

public class DashboardActivity extends BaseActivity<ActivityDashboardBinding> {

    private AuthRepository authRepository;
    private DrawerLayout drawerLayout;
    private TextView txtBookingStatus;

    @Override
    protected ActivityDashboardBinding inflateBinding(LayoutInflater inflater) {
        return ActivityDashboardBinding.inflate(inflater);
    }

    @Override
    protected void init() {

        SmartParkApplication app =
                (SmartParkApplication) getApplication();

        authRepository =
                app.getAppContainer().getAuthRepository();

        drawerLayout = binding.drawerLayout;

        txtBookingStatus = binding.txtBookingStatus;

        setupToolbar();

        setupNavigation();

        setupListeners();

        loadBooking();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooking();
    }

    private void setupToolbar() {

        binding.menuButton.setOnClickListener(v ->

                drawerLayout.openDrawer(GravityCompat.START)

        );
    }

    private void setupNavigation() {

        binding.navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_dashboard) {

                drawerLayout.closeDrawer(GravityCompat.START);

            }

            else if (id == R.id.nav_find_parking) {

                startActivity(
                        new Intent(
                                DashboardActivity.this,
                                PlacesActivity.class
                        )
                );

            }

            else if (id == R.id.nav_profile) {

                Toast.makeText(
                        this,
                        "Profile Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_pass) {

                Toast.makeText(
                        this,
                        "Parking Pass Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_refer) {

                Toast.makeText(
                        this,
                        "Refer & Earn Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_payment) {

                Toast.makeText(
                        this,
                        "Payment History Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_claims) {

                Toast.makeText(
                        this,
                        "Claims Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_settings) {

                Toast.makeText(
                        this,
                        "Settings Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_about) {

                Toast.makeText(
                        this,
                        "About Coming Soon",
                        Toast.LENGTH_SHORT
                ).show();

            }

            else if (id == R.id.nav_logout) {

                authRepository.logout();

                Intent intent =
                        new Intent(
                                DashboardActivity.this,
                                LoginActivity.class
                        );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);

                finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);

            return true;

        });

    }

    private void setupListeners() {

        binding.btnFindParking.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                DashboardActivity.this,
                                PlacesActivity.class
                        )
                )

        );

    }

    private void loadBooking() {

        SharedPreferences pref =
                getSharedPreferences("booking", MODE_PRIVATE);

        boolean active =
                pref.getBoolean("active", false);

        if (!active) {

            txtBookingStatus.setText("No Active Booking");

            return;
        }

        String booking =
                "🟢 ACTIVE BOOKING\n\n" +

                        "🅿 Slot : "
                        + pref.getString("slot", "") +

                        "\n🚗 Vehicle : "
                        + pref.getString("vehicle", "") +

                        "\n🔢 Vehicle No : "
                        + pref.getString("vehicleNo", "") +

                        "\n📅 Date : "
                        + pref.getString("date", "") +

                        "\n🕒 Time : "
                        + pref.getString("time", "") +

                        "\n⏳ Duration : "
                        + pref.getString("duration", "") +

                        "\n⚡ EV Charging : "
                        + (pref.getBoolean("ev", false) ? "Yes" : "No") +

                        "\n🛡 Security : "
                        + pref.getString("security", "Standard") +

                        "\n💰 Total Fee : ₹"
                        + pref.getInt("fee", 0) +

                        "\n\n✅ Status : BOOKED";

        txtBookingStatus.setText(booking);

    }

}