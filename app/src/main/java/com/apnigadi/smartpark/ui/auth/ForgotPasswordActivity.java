package com.apnigadi.smartpark.ui.auth;

import android.view.LayoutInflater;
import androidx.lifecycle.ViewModelProvider;
import com.apnigadi.smartpark.SmartParkApplication;
import com.apnigadi.smartpark.databinding.ActivityForgotPasswordBinding;
import com.apnigadi.smartpark.ui.base.BaseActivity;
import com.apnigadi.smartpark.ui.base.ViewModelFactory;

public class ForgotPasswordActivity extends BaseActivity<ActivityForgotPasswordBinding> {

    private ForgotPasswordViewModel viewModel;

    @Override
    protected ActivityForgotPasswordBinding inflateBinding(LayoutInflater inflater) {
        return ActivityForgotPasswordBinding.inflate(inflater);
    }

    @Override
    protected void init() {
        SmartParkApplication app = (SmartParkApplication) getApplication();
        ViewModelFactory factory = new ViewModelFactory(app.getAppContainer());
        viewModel = new ViewModelProvider(this, factory).get(ForgotPasswordViewModel.class);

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

        viewModel.getResetSuccess().observe(this, success -> {
            if (success != null && success) {
                showToast("Password reset link sent to your email!");
                finish();
            }
        });
    }

    private void setupListeners() {
        binding.sendLinkButton.setOnClickListener(v -> {
            String email = binding.emailEditText.getText() != null ? binding.emailEditText.getText().toString().trim() : "";
            viewModel.sendPasswordReset(email);
        });

        binding.backButton.setOnClickListener(v -> finish());
    }
}
