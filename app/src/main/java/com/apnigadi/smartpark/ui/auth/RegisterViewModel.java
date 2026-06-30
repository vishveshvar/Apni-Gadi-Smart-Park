package com.apnigadi.smartpark.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.apnigadi.smartpark.data.model.User;
import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.ui.base.BaseViewModel;
import com.apnigadi.smartpark.utils.ValidationUtils;

public class RegisterViewModel extends BaseViewModel {

    private final AuthRepository authRepository;
    private final MutableLiveData<Boolean> registerSuccess = new MutableLiveData<>();

    public RegisterViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LiveData<Boolean> getRegisterSuccess() {
        return registerSuccess;
    }

    public void registerUser(String fullName, String email, String phoneNumber, String vehicleNumber, String password, String confirmPassword) {
        if (ValidationUtils.isEmpty(fullName)) {
            setError("Full Name is required.");
            return;
        }
        if (ValidationUtils.isEmpty(email)) {
            setError("Email address is required.");
            return;
        }
        if (!ValidationUtils.isValidEmail(email)) {
            setError("Please enter a valid email address.");
            return;
        }
        if (ValidationUtils.isEmpty(phoneNumber)) {
            setError("Phone Number is required.");
            return;
        }
        if (!ValidationUtils.isValidPhoneNumber(phoneNumber)) {
            setError("Please enter a valid phone number.");
            return;
        }
        if (ValidationUtils.isEmpty(vehicleNumber)) {
            setError("Vehicle Number is required.");
            return;
        }
        if (!ValidationUtils.isValidVehicleNumber(vehicleNumber)) {
            setError("Invalid Vehicle Number format (e.g. DL-3C-AB-1234).");
            return;
        }
        if (ValidationUtils.isEmpty(password)) {
            setError("Password is required.");
            return;
        }
        if (!ValidationUtils.isValidPassword(password)) {
            setError("Password must be at least 6 characters.");
            return;
        }
        if (!ValidationUtils.doPasswordsMatch(password, confirmPassword)) {
            setError("Passwords do not match.");
            return;
        }

        setLoading(true);
        setError(null);

        User user = new User(null, fullName, email, phoneNumber, vehicleNumber, null, 0);

        authRepository.registerUser(user, password)
                .addOnCompleteListener(task -> {
                    setLoading(false);
                    if (task.isSuccessful()) {
                        registerSuccess.postValue(true);
                    } else {
                        String msg = task.getException() != null ? task.getException().getMessage() : "Registration failed.";
                        setError(msg);
                    }
                });
    }
}
