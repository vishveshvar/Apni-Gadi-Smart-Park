package com.apnigadi.smartpark.di;

import com.apnigadi.smartpark.data.repository.AuthRepository;
import com.apnigadi.smartpark.data.repository.AuthRepositoryImpl;
import com.apnigadi.smartpark.data.repository.SlotsRepository;
import com.apnigadi.smartpark.data.repository.SlotsRepositoryImpl;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class AppContainer {

    private final FirebaseAuth firebaseAuth;
    private final FirebaseFirestore firebaseFirestore;
    private final AuthRepository authRepository;
    private final SlotsRepository slotsRepository;

    public AppContainer() {
        this.firebaseAuth = FirebaseAuth.getInstance();
        this.firebaseFirestore = FirebaseFirestore.getInstance();
        this.authRepository = new AuthRepositoryImpl(firebaseAuth, firebaseFirestore);
        this.slotsRepository = new SlotsRepositoryImpl(firebaseFirestore);
    }

    public FirebaseAuth getFirebaseAuth() {
        return firebaseAuth;
    }

    public FirebaseFirestore getFirebaseFirestore() {
        return firebaseFirestore;
    }

    public AuthRepository getAuthRepository() {
        return authRepository;
    }

    public SlotsRepository getSlotsRepository() {
        return slotsRepository;
    }
}
