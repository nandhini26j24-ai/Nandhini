package com.suvia.proverbs.activities;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Proverb;

import java.util.Locale;

public class ProverbDetailActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {
    public static final String EXTRA_PROVERB_ID = "extra_proverb_id";
    public static final String EXTRA_CATEGORY_ID = "extra_category_id";

    private ProverbRepository repository;
    private PreferencesManager prefs;
    private long currentProverbId;
    private Long filterCategoryId;
    private Proverb currentProverb;

    private TextView tvCategory;
    private TextView tvDifficulty;
    private TextView tvTamil;
    private TextView tvTranslit;
    private TextView tvEquivalent;
    private TextView tvLiteral;
    private TextView tvMeaningEn;
    private TextView tvMeaningTa;
    private TextView tvExample;
    private MaterialButton btnFavorite;
    private MaterialButton btnLearned;

    private TextToSpeech tts;
    private boolean ttsReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proverb_detail);

        repository = new ProverbRepository(this);
        prefs = new PreferencesManager(this);
        currentProverbId = getIntent().getLongExtra(EXTRA_PROVERB_ID, -1L);
        long catExtra = getIntent().getLongExtra(EXTRA_CATEGORY_ID, -1L);
        filterCategoryId = catExtra > 0 ? catExtra : null;

        MaterialToolbar toolbar = findViewById(R.id.toolbar_detail);
        toolbar.setNavigationOnClickListener(v -> finish());

        tvCategory = findViewById(R.id.tv_detail_category);
        tvDifficulty = findViewById(R.id.tv_detail_difficulty);
        tvTamil = findViewById(R.id.tv_detail_tamil);
        tvTranslit = findViewById(R.id.tv_detail_translit);
        tvEquivalent = findViewById(R.id.tv_detail_equivalent);
        tvLiteral = findViewById(R.id.tv_detail_literal);
        tvMeaningEn = findViewById(R.id.tv_detail_meaning_en);
        tvMeaningTa = findViewById(R.id.tv_detail_meaning_ta);
        tvExample = findViewById(R.id.tv_detail_example);
        btnFavorite = findViewById(R.id.btn_detail_favorite);
        btnLearned = findViewById(R.id.btn_detail_learned);

        btnFavorite.setOnClickListener(v -> {
            if (currentProverb != null) {
                boolean next = !currentProverb.isFavorite();
                repository.setFavorite(currentProverb.getId(), next);
                currentProverb.setFavorite(next);
                updateActionButtons();
            }
        });

        btnLearned.setOnClickListener(v -> {
            if (currentProverb != null) {
                boolean next = !currentProverb.isLearned();
                repository.setLearned(currentProverb.getId(), next);
                currentProverb.setLearned(next);
                updateActionButtons();
            }
        });

        findViewById(R.id.btn_detail_copy).setOnClickListener(v -> copyProverb());
        findViewById(R.id.btn_detail_share).setOnClickListener(v -> shareProverb());
        findViewById(R.id.btn_detail_speak).setOnClickListener(v -> speakProverb());

        findViewById(R.id.btn_previous).setOnClickListener(v -> {
            currentProverbId = repository.getAdjacentProverbId(currentProverbId, filterCategoryId, false);
            bindProverb();
        });

        findViewById(R.id.btn_next).setOnClickListener(v -> {
            currentProverbId = repository.getAdjacentProverbId(currentProverbId, filterCategoryId, true);
            bindProverb();
        });

        tts = new TextToSpeech(this, this);
        bindProverb();
    }

    private void bindProverb() {
        currentProverb = repository.getProverbById(currentProverbId);
        if (currentProverb == null) {
            finish();
            return;
        }

        float scale = prefs.getFontScale();
        tvCategory.setText(currentProverb.getCategoryNameEn() + " · " + currentProverb.getCategoryNameTa());
        tvDifficulty.setText(currentProverb.getDifficultyLabel());
        tvTamil.setText(currentProverb.getTamilText());
        tvTamil.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f * scale);
        tvTranslit.setText(currentProverb.getTransliteration());
        tvTranslit.setVisibility(prefs.isShowTransliteration() ? View.VISIBLE : View.GONE);
        tvEquivalent.setText(currentProverb.getEnglishEquivalent());
        tvEquivalent.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17f * scale);
        tvLiteral.setText(currentProverb.getEnglishLiteral());
        tvLiteral.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f * scale);
        tvMeaningEn.setText(currentProverb.getMeaningEn());
        tvMeaningEn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f * scale);
        tvMeaningTa.setText(currentProverb.getMeaningTa());
        tvMeaningTa.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f * scale);
        tvExample.setText(currentProverb.getExampleUsage());
        updateActionButtons();
    }

    private void updateActionButtons() {
        btnFavorite.setText(currentProverb.isFavorite()
                ? R.string.action_favorited : R.string.action_favorite);
        btnLearned.setText(currentProverb.isLearned()
                ? R.string.action_learned : R.string.action_mark_learned);
    }

    private String formatShareText() {
        return currentProverb.getTamilText() + "\n"
                + "(" + currentProverb.getTransliteration() + ")\n\n"
                + "English Equivalent: " + currentProverb.getEnglishEquivalent() + "\n"
                + "Meaning: " + currentProverb.getMeaningEn() + "\n"
                + "— Shared via SUVIA";
    }

    private void copyProverb() {
        if (currentProverb == null) {
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText("SUVIA Proverb", formatShareText()));
            Toast.makeText(this, R.string.copied_to_clipboard, Toast.LENGTH_SHORT).show();
        }
    }

    private void shareProverb() {
        if (currentProverb == null) {
            return;
        }
        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.setType("text/plain");
        sendIntent.putExtra(Intent.EXTRA_TEXT, formatShareText());
        startActivity(Intent.createChooser(sendIntent, getString(R.string.action_share)));
    }

    private void speakProverb() {
        if (!ttsReady || currentProverb == null) {
            Toast.makeText(this, R.string.tts_unavailable, Toast.LENGTH_SHORT).show();
            return;
        }
        tts.setLanguage(Locale.ENGLISH);
        String speech = currentProverb.getEnglishEquivalent() + ". " + currentProverb.getMeaningEn();
        tts.speak(speech, TextToSpeech.QUEUE_FLUSH, null, "suvia_proverb");
    }

    @Override
    public void onInit(int status) {
        ttsReady = (status == TextToSpeech.SUCCESS);
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
