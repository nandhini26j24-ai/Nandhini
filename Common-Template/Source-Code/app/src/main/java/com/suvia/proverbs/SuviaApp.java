package com.suvia.proverbs;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.suvia.proverbs.database.PreferencesManager;

public class SuviaApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        PreferencesManager prefs = new PreferencesManager(this);
        AppCompatDelegate.setDefaultNightMode(prefs.getNightMode());
        AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(prefs.getLanguage())
        );
    }
}
