package com.apnigadi.smartpark.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.ui.base.BaseViewModel;
import com.apnigadi.smartpark.utils.ValidationUtils;

public class LoginViewModel extends BaseViewModel {

    private final AuthRepository authRepository;
    private final MutableLiveData<Boolean> loginSuccess = new MutableLiveData<>();

    public LoginViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LiveData<Boolean> getLoginSuccess() {
        return loginSuccess;
    }

    public void loginUser(String email, String password) {
        if (ValidationUtils.isEmpty(email)) {
            setError("Email address is required.");
            return;
        }
        if (!ValidationUtils.isValidEmail(email)) {
            setError("Please enter a valid email address.");
            return;
        }
        if (ValidationUtils.isEmpty(password)) {
            setError("Password is required.");
            return;
        }

        setLoading(true);
        setError(null);

        authRepository.loginUser(email, password)
                .addOnCompleteListener(task -> {
                    setLoading(false);
                    if (task.isSuccessful()) {
                        loginSuccess.postValue(true);
                    } else {
                        String msg = task.getException() != null ? task.getException().getMessage() : "Sign-in failed. Please verify credentials.";
                        setError(msg);
                    }
                });
    }
}
