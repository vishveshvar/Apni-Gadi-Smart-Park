package com.apnigadi.smartpark.data.repository;

import com.apnigadi.smartpark.data.model.User;
import com.apnigadi.smartpark.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class AuthRepositoryImpl implements AuthRepository {

    private final FirebaseAuth firebaseAuth;
    private final FirebaseFirestore firebaseFirestore;

    public AuthRepositoryImpl(FirebaseAuth firebaseAuth, FirebaseFirestore firebaseFirestore) {
        this.firebaseAuth = firebaseAuth;
        this.firebaseFirestore = firebaseFirestore;
    }

    @Override
    public Task<AuthResult> registerUser(User user, String password) {
        return firebaseAuth.createUserWithEmailAndPassword(user.getEmail(), password)
                .continueWithTask(task -> {
                    if (!task.isSuccessful()) {
                        if (task.getException() != null) {
                            throw task.getException();
                        }
                        throw new Exception("Authentication registration failed.");
                    }
                    AuthResult authResult = task.getResult();
                    if (authResult == null || authResult.getUser() == null) {
                        throw new Exception("Authentication registration resulted in empty credentials.");
                    }
                    String uid = authResult.getUser().getUid();
                    user.setUid(uid);
                    user.setRole(Constants.ROLE_USER);
                    user.setCreatedAt(System.currentTimeMillis());

                    // Save the user profile to Firestore database
                    return firebaseFirestore.collection(Constants.COLLECTION_USERS)
                            .document(uid)
                            .set(user)
                            .continueWith(saveTask -> {
                                if (!saveTask.isSuccessful()) {
                                    if (saveTask.getException() != null) {
                                        throw saveTask.getException();
                                    }
                                    throw new Exception("Failed to save profile to database.");
                                }
                                return authResult;
                            });
                });
    }

    @Override
    public Task<AuthResult> loginUser(String email, String password) {
        return firebaseAuth.signInWithEmailAndPassword(email, password);
    }

    @Override
    public void logout() {
        firebaseAuth.signOut();
    }

    @Override
    public Task<Void> resetPassword(String email) {
        return firebaseAuth.sendPasswordResetEmail(email);
    }

    @Override
    public FirebaseUser getCurrentUser() {
        return firebaseAuth.getCurrentUser();
    }

    @Override
    public Task<User> getUserDetails(String uid) {
        return firebaseFirestore.collection(Constants.COLLECTION_USERS)
                .document(uid)
                .get()
                .continueWith(task -> {
                    if (!task.isSuccessful()) {
                        if (task.getException() != null) {
                            throw task.getException();
                        }
                        throw new Exception("Failed to retrieve profile from database.");
                    }
                    DocumentSnapshot document = task.getResult();
                    if (document != null && document.exists()) {
                        User user = document.toObject(User.class);
                        if (user != null) {
                            return user;
                        }
                    }
                    throw new Exception("User profile document does not exist.");
                });
    }
}
