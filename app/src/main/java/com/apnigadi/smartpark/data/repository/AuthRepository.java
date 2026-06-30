package com.apnigadi.smartpark.data.repository;

import com.apnigadi.smartpark.data.model.User;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;

public interface AuthRepository {
    Task<AuthResult> registerUser(User user, String password);
    Task<AuthResult> loginUser(String email, String password);
    void logout();
    Task<Void> resetPassword(String email);
    FirebaseUser getCurrentUser();
    Task<User> getUserDetails(String uid);
}
