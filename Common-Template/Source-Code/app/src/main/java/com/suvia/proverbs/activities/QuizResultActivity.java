package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.MainActivity;

public class QuizResultActivity extends AppCompatActivity {
    public static final String EXTRA_SCORE = "extra_score";
    public static final String EXTRA_TOTAL = "extra_total";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        int score = getIntent().getIntExtra(EXTRA_SCORE, 0);
        int total = getIntent().getIntExtra(EXTRA_TOTAL, 0);
        int percent = total == 0 ? 0 : Math.round((score * 100f) / total);
        String mode = getIntent().getStringExtra(QuizActivity.EXTRA_MODE);
        int count = getIntent().getIntExtra(QuizActivity.EXTRA_COUNT, total > 0 ? total : 5);
        long categoryId = getIntent().getLongExtra(QuizActivity.EXTRA_CATEGORY_ID, -1L);

        TextView tvScore = findViewById(R.id.tv_result_score);
        TextView tvPercent = findViewById(R.id.tv_result_percent);
        TextView tvMessage = findViewById(R.id.tv_result_message);

        tvScore.setText(score + " / " + total);
        tvPercent.setText(percent + "% Accuracy");

        if (percent >= 80) {
            tvMessage.setText("Excellent mastery of Tamil & English proverbs!");
        } else if (percent >= 50) {
            tvMessage.setText("Good progress! Keep exploring to master the rest.");
        } else {
            tvMessage.setText("Great start! Review the proverbs and try again.");
        }

        findViewById(R.id.btn_result_retry).setOnClickListener(v -> {
            Intent restart = new Intent(this, QuizActivity.class);
            if (mode != null) {
                restart.putExtra(QuizActivity.EXTRA_MODE, mode);
            }
            restart.putExtra(QuizActivity.EXTRA_COUNT, count);
            restart.putExtra(QuizActivity.EXTRA_CATEGORY_ID, categoryId);
            startActivity(restart);
            finish();
        });
        findViewById(R.id.btn_result_done).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_OPEN_TAB, R.id.nav_home);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}
