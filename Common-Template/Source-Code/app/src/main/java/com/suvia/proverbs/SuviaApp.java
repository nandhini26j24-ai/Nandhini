package com.suvia.proverbs;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

import com.suvia.proverbs.data.PreferencesManager;

public class SuviaApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        PreferencesManager prefs = new PreferencesManager(this);
        AppCompatDelegate.setDefaultNightMode(prefs.getNightMode());
    }
}
