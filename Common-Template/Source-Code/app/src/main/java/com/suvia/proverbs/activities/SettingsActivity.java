package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;

public class SettingsActivity extends AppCompatActivity {
    private PreferencesManager prefs;
    private ProverbRepository repository;
    private TextView tvQuizSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = new PreferencesManager(this);
        repository = new ProverbRepository(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar_settings);
        toolbar.setNavigationOnClickListener(v -> finish());

        ChipGroup chipGroupLanguage = findViewById(R.id.chip_group_language);
        String currentLang = prefs.getLanguage();
        if (PreferencesManager.LANG_TAMIL.equals(currentLang)) {
            chipGroupLanguage.check(R.id.chip_lang_tamil);
        } else {
            chipGroupLanguage.check(R.id.chip_lang_english);
        }
        chipGroupLanguage.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String nextLang = checkedIds.contains(R.id.chip_lang_tamil)
                    ? PreferencesManager.LANG_TAMIL
                    : PreferencesManager.LANG_ENGLISH;
            if (!nextLang.equals(prefs.getLanguage())) {
                prefs.setLanguage(nextLang);
                AppCompatDelegate.setApplicationLocales(
                        LocaleListCompat.forLanguageTags(nextLang)
                );
            }
        });

        MaterialSwitch switchTranslit = findViewById(R.id.switch_translit);
        switchTranslit.setChecked(prefs.isShowTransliteration());
        switchTranslit.setOnCheckedChangeListener((buttonView, isChecked) ->
                prefs.setShowTransliteration(isChecked));

        ChipGroup chipGroupFont = findViewById(R.id.chip_group_font);
        float scale = prefs.getFontScale();
        if (scale >= PreferencesManager.FONT_XLARGE - 0.01f) {
            chipGroupFont.check(R.id.chip_font_xlarge);
        } else if (scale >= PreferencesManager.FONT_LARGE - 0.01f) {
            chipGroupFont.check(R.id.chip_font_large);
        } else {
            chipGroupFont.check(R.id.chip_font_normal);
        }
        chipGroupFont.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chip_font_xlarge)) {
                prefs.setFontScale(PreferencesManager.FONT_XLARGE);
            } else if (checkedIds.contains(R.id.chip_font_large)) {
                prefs.setFontScale(PreferencesManager.FONT_LARGE);
            } else {
                prefs.setFontScale(PreferencesManager.FONT_NORMAL);
            }
        });

        ChipGroup chipGroupTheme = findViewById(R.id.chip_group_theme);
        int nightMode = prefs.getNightMode();
        if (nightMode == AppCompatDelegate.MODE_NIGHT_YES) {
            chipGroupTheme.check(R.id.chip_theme_dark);
        } else if (nightMode == AppCompatDelegate.MODE_NIGHT_NO) {
            chipGroupTheme.check(R.id.chip_theme_light);
        } else {
            chipGroupTheme.check(R.id.chip_theme_system);
        }
        chipGroupTheme.setOnCheckedStateChangeListener((group, checkedIds) -> {
            int nextMode = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM;
            if (checkedIds.contains(R.id.chip_theme_dark)) {
                nextMode = AppCompatDelegate.MODE_NIGHT_YES;
            } else if (checkedIds.contains(R.id.chip_theme_light)) {
                nextMode = AppCompatDelegate.MODE_NIGHT_NO;
            }
            prefs.setNightMode(nextMode);
            AppCompatDelegate.setDefaultNightMode(nextMode);
        });

        tvQuizSummary = findViewById(R.id.tv_settings_quiz_summary);
        findViewById(R.id.btn_settings_view_history).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_OPEN_TAB, R.id.nav_quiz);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btn_reset_progress).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.reset_confirm_title)
                        .setMessage(R.string.reset_confirm_message)
                        .setNegativeButton(R.string.cancel, null)
                        .setPositiveButton(R.string.reset, (dialog, which) -> {
                            repository.resetProgress();
                            updateQuizSummary();
                            Toast.makeText(this, R.string.reset_done, Toast.LENGTH_SHORT).show();
                        })
                        .show());
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateQuizSummary();
    }

    private void updateQuizSummary() {
        int taken = repository.getTotalQuizCount();
        int best = repository.getBestQuizScorePercent();
        tvQuizSummary.setText("Best Score: " + best + "%  •  Quizzes Taken: " + taken);
    }
}
