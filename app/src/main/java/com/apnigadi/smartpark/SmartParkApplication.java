package com.apnigadi.smartpark;

import android.app.Application;
import com.apnigadi.smartpark.di.AppContainer;

public class SmartParkApplication extends Application {

    private AppContainer appContainer;

    @Override
    public void onCreate() {
        super.onCreate();
        appContainer = new AppContainer();
    }

    public AppContainer getAppContainer() {
        return appContainer;
    }
}
