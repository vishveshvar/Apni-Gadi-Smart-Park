package com.apnigadi.smartpark.ui.auth;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import androidx.lifecycle.ViewModelProvider;
import com.apnigadi.smartpark.SmartParkApplication;
import com.apnigadi.smartpark.databinding.ActivityLoginBinding;
import com.apnigadi.smartpark.ui.base.BaseActivity;
import com.apnigadi.smartpark.ui.base.ViewModelFactory;
import com.apnigadi.smartpark.ui.dashboard.DashboardActivity;
import com.apnigadi.smartpark.utils.Constants;

public class LoginActivity extends BaseActivity<ActivityLoginBinding> {

    private LoginViewModel viewModel;
    private SharedPreferences sharedPreferences;

    @Override
    protected ActivityLoginBinding inflateBinding(LayoutInflater inflater) {
        return ActivityLoginBinding.inflate(inflater);
    }

    @Override
    protected void init() {
        SmartParkApplication app = (SmartParkApplication) getApplication();
        ViewModelFactory factory = new ViewModelFactory(app.getAppContainer());
        viewModel = new ViewModelProvider(this, factory).get(LoginViewModel.class);

        sharedPreferences = getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE);

        setupObservers();
        setupListeners();
        loadSavedCredentials();
    }

    private void setupObservers() {
        viewModel.getIsLoading().observe(this, this::showLoading);

        viewModel.getErrorMessage().observe(this, error -> {
            if (error != null) {
                showToast(error);
            }
        });

        viewModel.getLoginSuccess().observe(this, success -> {
            if (success != null && success) {
                saveCredentialsIfRequired();
                showToast("Login Successful!");
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            }
        });
    }

    private void setupListeners() {
        binding.loginButton.setOnClickListener(v -> {
            String email = binding.emailEditText.getText() != null ? binding.emailEditText.getText().toString().trim() : "";
            String password = binding.passwordEditText.getText() != null ? binding.passwordEditText.getText().toString() : "";
            viewModel.loginUser(email, password);
        });

        binding.registerRedirectText.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        binding.forgotPasswordText.setOnClickListener(v -> {
            startActivity(new Intent(this, ForgotPasswordActivity.class));
        });
    }

    private void loadSavedCredentials() {
        boolean rememberMe = sharedPreferences.getBoolean(Constants.KEY_REMEMBER_ME, false);
        binding.rememberMeCheckbox.setChecked(rememberMe);

        if (rememberMe) {
            String savedEmail = sharedPreferences.getString(Constants.KEY_LOGGED_IN_EMAIL, "");
            binding.emailEditText.setText(savedEmail);
        }
    }

    private void saveCredentialsIfRequired() {
        boolean rememberMe = binding.rememberMeCheckbox.isChecked();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(Constants.KEY_REMEMBER_ME, rememberMe);

        if (rememberMe) {
            String email = binding.emailEditText.getText() != null ? binding.emailEditText.getText().toString().trim() : "";
            editor.putString(Constants.KEY_LOGGED_IN_EMAIL, email);
        } else {
            editor.remove(Constants.KEY_LOGGED_IN_EMAIL);
        }
        editor.apply();
    }
}
