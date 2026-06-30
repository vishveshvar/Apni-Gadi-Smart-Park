package com.apnigadi.smartpark.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.ui.base.BaseViewModel;
import com.apnigadi.smartpark.utils.ValidationUtils;

public class ForgotPasswordViewModel extends BaseViewModel {

    private final AuthRepository authRepository;
    private final MutableLiveData<Boolean> resetSuccess = new MutableLiveData<>();

    public ForgotPasswordViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LiveData<Boolean> getResetSuccess() {
        return resetSuccess;
    }

    public void sendPasswordReset(String email) {
        if (ValidationUtils.isEmpty(email)) {
            setError("Email address is required.");
            return;
        }
        if (!ValidationUtils.isValidEmail(email)) {
            setError("Please enter a valid email address.");
            return;
        }

        setLoading(true);
        setError(null);

        authRepository.resetPassword(email)
                .addOnCompleteListener(task -> {
                    setLoading(false);
                    if (task.isSuccessful()) {
                        resetSuccess.postValue(true);
                    } else {
                        String msg = task.getException() != null ? task.getException().getMessage() : "Failed to send reset link.";
                        setError(msg);
                    }
                });
    }
}
