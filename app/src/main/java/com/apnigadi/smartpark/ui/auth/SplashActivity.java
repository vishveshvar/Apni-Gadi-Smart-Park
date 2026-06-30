package com.apnigadi.smartpark.ui.auth;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import com.apnigadi.smartpark.SmartParkApplication;
import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.databinding.ActivitySplashBinding;
import com.apnigadi.smartpark.ui.base.BaseActivity;
import com.apnigadi.smartpark.ui.dashboard.DashboardActivity;

public class SplashActivity extends BaseActivity<ActivitySplashBinding> {

    private AuthRepository authRepository;

    @Override
    protected ActivitySplashBinding inflateBinding(LayoutInflater inflater) {
        return ActivitySplashBinding.inflate(inflater);
    }

    @Override
    protected void init() {
        SmartParkApplication app = (SmartParkApplication) getApplication();
        authRepository = app.getAppContainer().getAuthRepository();

        // 2 seconds delay for branding presentation before redirection checks
        new Handler(Looper.getMainLooper()).postDelayed(this::checkAuthState, 2000);
    }

    private void checkAuthState() {
        if (authRepository.getCurrentUser() != null) {
            startActivity(new Intent(this, DashboardActivity.class));
        } else {
            startActivity(new Intent(this, LoginActivity.class));
        }
        finish();
    }
}
