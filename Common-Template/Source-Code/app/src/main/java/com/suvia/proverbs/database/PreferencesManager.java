package com.suvia.proverbs.database;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

public class PreferencesManager {
    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_SHOW_TRANSLIT = "show_transliteration";
    private static final String KEY_FONT_SCALE = "font_scale";
    private static final String KEY_NIGHT_MODE = "night_mode";
    private static final String KEY_LANGUAGE = "app_language";
    private static final String KEY_DAILY_DATE = "daily_proverb_date";
    private static final String KEY_DAILY_PROVERB_ID = "daily_proverb_id";

    public static final String LANG_ENGLISH = "en";
    public static final String LANG_TAMIL = "ta";

    public static final float FONT_NORMAL = 1.0f;
    public static final float FONT_LARGE = 1.15f;
    public static final float FONT_XLARGE = 1.3f;

    private final SharedPreferences prefs;

    public PreferencesManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isShowTransliteration() {
        return prefs.getBoolean(KEY_SHOW_TRANSLIT, true);
    }

    public void setShowTransliteration(boolean show) {
        prefs.edit().putBoolean(KEY_SHOW_TRANSLIT, show).apply();
    }

    public float getFontScale() {
        return prefs.getFloat(KEY_FONT_SCALE, FONT_NORMAL);
    }

    public void setFontScale(float scale) {
        prefs.edit().putFloat(KEY_FONT_SCALE, scale).apply();
    }

    public int getNightMode() {
        return prefs.getInt(KEY_NIGHT_MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }

    public void setNightMode(int mode) {
        prefs.edit().putInt(KEY_NIGHT_MODE, mode).apply();
    }

    public String getLanguage() {
        return prefs.getString(KEY_LANGUAGE, LANG_ENGLISH);
    }

    public void setLanguage(String languageTag) {
        prefs.edit().putString(KEY_LANGUAGE, languageTag).apply();
    }

    public String getDailyProverbDate() {
        return prefs.getString(KEY_DAILY_DATE, "");
    }

    public long getDailyProverbId() {
        return prefs.getLong(KEY_DAILY_PROVERB_ID, -1L);
    }

    public void setDailyProverb(String isoDate, long proverbId) {
        prefs.edit()
                .putString(KEY_DAILY_DATE, isoDate)
                .putLong(KEY_DAILY_PROVERB_ID, proverbId)
                .apply();
    }
}
