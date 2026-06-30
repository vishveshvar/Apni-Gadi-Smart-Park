package com.apnigadi.smartpark.ui.base;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.apnigadi.smartpark.di.AppContainer;
import com.apnigadi.smartpark.ui.auth.ForgotPasswordViewModel;
import com.apnigadi.smartpark.ui.auth.LoginViewModel;
import com.apnigadi.smartpark.ui.auth.RegisterViewModel;
import com.apnigadi.smartpark.ui.booking.BookingViewModel;
import com.apnigadi.smartpark.ui.parkingslots.SlotsViewModel;
import com.apnigadi.smartpark.ui.profile.ProfileViewModel;

public class ViewModelFactory implements ViewModelProvider.Factory {

    private final AppContainer appContainer;

    public ViewModelFactory(AppContainer appContainer) {
        this.appContainer = appContainer;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(LoginViewModel.class)) {
            return (T) new LoginViewModel(appContainer.getAuthRepository());
        } else if (modelClass.isAssignableFrom(RegisterViewModel.class)) {
            return (T) new RegisterViewModel(appContainer.getAuthRepository());
        } else if (modelClass.isAssignableFrom(ForgotPasswordViewModel.class)) {
            return (T) new ForgotPasswordViewModel(appContainer.getAuthRepository());
        } else if (modelClass.isAssignableFrom(SlotsViewModel.class)) {
            return (T) new SlotsViewModel();
        } else if (modelClass.isAssignableFrom(BookingViewModel.class)) {
            return (T) new BookingViewModel();
        } else if (modelClass.isAssignableFrom(ProfileViewModel.class)) {
            return (T) new ProfileViewModel();
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
