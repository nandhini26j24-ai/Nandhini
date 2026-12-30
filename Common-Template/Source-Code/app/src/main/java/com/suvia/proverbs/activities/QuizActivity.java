package com.suvia.proverbs.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.models.QuizQuestion;
import com.suvia.proverbs.utils.QuizGenerator;

import java.util.List;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {
    public static final String EXTRA_MODE = "extra_mode";
    public static final String EXTRA_COUNT = "extra_count";
    public static final String EXTRA_CATEGORY_ID = "extra_category_id";

    private ProverbRepository repository;
    private PreferencesManager prefs;
    private List<QuizQuestion> questions;
    private String mode;
    private long categoryId;

    private int currentIndex = 0;
    private int score = 0;
    private boolean answered = false;

    private ProgressBar progressQuiz;
    private TextView tvCounter;
    private TextView tvScore;
    private TextView tvPromptLabel;
    private TextView tvPrompt;
    private TextView tvSubtext;
    private MaterialButton[] optionButtons;
    private MaterialCardView cardFeedback;
    private TextView tvFeedbackTitle;
    private TextView tvFeedbackBody;
    private MaterialButton btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        repository = new ProverbRepository(this);
        prefs = new PreferencesManager(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar_quiz);
        toolbar.setNavigationOnClickListener(v -> finish());

        progressQuiz = findViewById(R.id.progress_quiz);
        tvCounter = findViewById(R.id.tv_quiz_counter);
        tvScore = findViewById(R.id.tv_quiz_score);
        tvPromptLabel = findViewById(R.id.tv_quiz_prompt_label);
        tvPrompt = findViewById(R.id.tv_quiz_prompt);
        tvSubtext = findViewById(R.id.tv_quiz_subtext);
        cardFeedback = findViewById(R.id.card_feedback);
        tvFeedbackTitle = findViewById(R.id.tv_feedback_title);
        tvFeedbackBody = findViewById(R.id.tv_feedback_body);
        btnNext = findViewById(R.id.btn_quiz_next);

        optionButtons = new MaterialButton[]{
                findViewById(R.id.btn_option_0),
                findViewById(R.id.btn_option_1),
                findViewById(R.id.btn_option_2),
                findViewById(R.id.btn_option_3)
        };

        mode = getIntent().getStringExtra(EXTRA_MODE);
        if (mode == null) {
            mode = QuizGenerator.MODE_TA_TO_EN;
        }
        int requestedCount = getIntent().getIntExtra(EXTRA_COUNT, 5);
        categoryId = getIntent().getLongExtra(EXTRA_CATEGORY_ID, -1L);

        List<Proverb> all = repository.getAllProverbs();
        List<Proverb> pool = (categoryId > 0)
                ? repository.getProverbs(null, categoryId, "ALL")
                : all;

        questions = QuizGenerator.generate(pool, all, mode, requestedCount, new Random());
        if (questions.isEmpty()) {
            finish();
            return;
        }

        for (int i = 0; i < optionButtons.length; i++) {
            final int optionIdx = i;
            optionButtons[i].setOnClickListener(v -> handleAnswer(optionIdx));
        }

        btnNext.setOnClickListener(v -> {
            if (currentIndex < questions.size() - 1) {
                currentIndex++;
                renderQuestion();
            } else {
                finishQuiz();
            }
        });

        renderQuestion();
    }

    private void renderQuestion() {
        answered = false;
        QuizQuestion q = questions.get(currentIndex);
        int total = questions.size();

        tvCounter.setText("Question " + (currentIndex + 1) + " of " + total);
        tvScore.setText("Score: " + score + "/" + total);
        progressQuiz.setProgress(Math.round(((currentIndex) * 100f) / total));
        tvPromptLabel.setText(q.getPromptLabel());
        tvPrompt.setText(q.getPromptText());
        tvSubtext.setText(q.getPromptSubtext());
        tvSubtext.setVisibility(prefs.isShowTransliteration() ? View.VISIBLE : View.GONE);

        cardFeedback.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        btnNext.setText(currentIndex == total - 1 ? R.string.quiz_finish : R.string.quiz_next);

        int defaultStroke = ContextCompat.getColor(this, R.color.suvia_outline);
        int defaultText = ContextCompat.getColor(this, R.color.suvia_text_primary);
        int transparent = ContextCompat.getColor(this, android.R.color.transparent);

        for (int i = 0; i < optionButtons.length; i++) {
            MaterialButton btn = optionButtons[i];
            if (i < q.getOptions().size()) {
                btn.setVisibility(View.VISIBLE);
                btn.setText(q.getOptions().get(i));
                btn.setEnabled(true);
                btn.setBackgroundTintList(ColorStateList.valueOf(transparent));
                btn.setStrokeColor(ColorStateList.valueOf(defaultStroke));
                btn.setTextColor(defaultText);
            } else {
                btn.setVisibility(View.GONE);
            }
        }
    }

    private void handleAnswer(int selectedIndex) {
        if (answered) {
            return;
        }
        answered = true;
        QuizQuestion q = questions.get(currentIndex);
        boolean isCorrect = (selectedIndex == q.getCorrectIndex());
        if (isCorrect) {
            score++;
        }
        tvScore.setText("Score: " + score + "/" + questions.size());

        int successColor = ContextCompat.getColor(this, R.color.suvia_success);
        int successBg = ContextCompat.getColor(this, R.color.suvia_success_bg);
        int errorColor = ContextCompat.getColor(this, R.color.suvia_error);
        int errorBg = ContextCompat.getColor(this, R.color.suvia_error_bg);

        for (int i = 0; i < optionButtons.length; i++) {
            MaterialButton btn = optionButtons[i];
            btn.setEnabled(false);
            if (i == q.getCorrectIndex()) {
                btn.setBackgroundTintList(ColorStateList.valueOf(successBg));
                btn.setStrokeColor(ColorStateList.valueOf(successColor));
                btn.setTextColor(successColor);
            } else if (i == selectedIndex) {
                btn.setBackgroundTintList(ColorStateList.valueOf(errorBg));
                btn.setStrokeColor(ColorStateList.valueOf(errorColor));
                btn.setTextColor(errorColor);
            }
        }

        cardFeedback.setCardBackgroundColor(isCorrect ? successBg : errorBg);
        tvFeedbackTitle.setText(isCorrect ? R.string.quiz_correct : R.string.quiz_incorrect);
        tvFeedbackTitle.setTextColor(isCorrect ? successColor : errorColor);
        tvFeedbackBody.setText(q.getExplanation());
        cardFeedback.setVisibility(View.VISIBLE);
        btnNext.setVisibility(View.VISIBLE);

        progressQuiz.setProgress(Math.round(((currentIndex + 1) * 100f) / questions.size()));
    }

    private void finishQuiz() {
        Long cat = categoryId > 0 ? categoryId : null;
        repository.recordQuizAttempt(mode, cat, score, questions.size());

        Intent intent = new Intent(this, QuizResultActivity.class);
        intent.putExtra(QuizResultActivity.EXTRA_SCORE, score);
        intent.putExtra(QuizResultActivity.EXTRA_TOTAL, questions.size());
        intent.putExtra(QuizActivity.EXTRA_MODE, mode);
        intent.putExtra(QuizActivity.EXTRA_COUNT, questions.size());
        intent.putExtra(QuizActivity.EXTRA_CATEGORY_ID, categoryId);
        startActivity(intent);
        finish();
    }
}
