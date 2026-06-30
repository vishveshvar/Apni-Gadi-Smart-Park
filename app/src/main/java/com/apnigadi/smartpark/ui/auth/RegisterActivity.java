package com.apnigadi.smartpark.ui.auth;

import android.content.Intent;
import android.view.LayoutInflater;
import androidx.lifecycle.ViewModelProvider;
import com.apnigadi.smartpark.SmartParkApplication;
import com.apnigadi.smartpark.databinding.ActivityRegisterBinding;
import com.apnigadi.smartpark.ui.base.BaseActivity;
import com.apnigadi.smartpark.ui.base.ViewModelFactory;
import com.apnigadi.smartpark.ui.dashboard.DashboardActivity;

public class RegisterActivity extends BaseActivity<ActivityRegisterBinding> {

    private RegisterViewModel viewModel;

    @Override
    protected ActivityRegisterBinding inflateBinding(LayoutInflater inflater) {
        return ActivityRegisterBinding.inflate(inflater);
    }

    @Override
    protected void init() {
        SmartParkApplication app = (SmartParkApplication) getApplication();
        ViewModelFactory factory = new ViewModelFactory(app.getAppContainer());
        viewModel = new ViewModelProvider(this, factory).get(RegisterViewModel.class);

        setupObservers();
        setupListeners();
    }

    private void setupObservers() {
        viewModel.getIsLoading().observe(this, this::showLoading);

        viewModel.getErrorMessage().observe(this, error -> {
            if (error != null) {
                showToast(error);
            }
        });

        viewModel.getRegisterSuccess().observe(this, success -> {
            if (success != null && success) {
                showToast("Registration Successful!");
                Intent intent = new Intent(this, DashboardActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void setupListeners() {
        binding.registerButton.setOnClickListener(v -> {
            String fullName = binding.fullNameEditText.getText() != null ? binding.fullNameEditText.getText().toString().trim() : "";
            String email = binding.emailEditText.getText() != null ? binding.emailEditText.getText().toString().trim() : "";
            String phone = binding.phoneEditText.getText() != null ? binding.phoneEditText.getText().toString().trim() : "";
            String vehicle = binding.vehicleEditText.getText() != null ? binding.vehicleEditText.getText().toString().trim() : "";
            String password = binding.passwordEditText.getText() != null ? binding.passwordEditText.getText().toString() : "";
            String confirmPassword = binding.confirmPasswordEditText.getText() != null ? binding.confirmPasswordEditText.getText().toString() : "";

            viewModel.registerUser(fullName, email, phone, vehicle, password, confirmPassword);
        });

        binding.loginRedirectText.setOnClickListener(v -> {
            finish();
        });
    }
}
