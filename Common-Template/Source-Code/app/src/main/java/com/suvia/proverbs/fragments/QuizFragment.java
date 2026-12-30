package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.QuizActivity;
import com.suvia.proverbs.adapters.QuizHistoryAdapter;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.QuizAttempt;
import com.suvia.proverbs.utils.QuizGenerator;

import java.util.ArrayList;
import java.util.List;

public class QuizFragment extends Fragment {
    private ProverbRepository repository;
    private QuizHistoryAdapter historyAdapter;
    private TextView tvBestScore;
    private TextView tvTotalTaken;
    private TextView tvHistoryEmpty;
    private ChipGroup chipGroupMode;
    private ChipGroup chipGroupLength;
    private Spinner spinnerCategory;
    private final List<Category> categories = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        return inflater.inflate(R.layout.fragment_quiz, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new ProverbRepository(requireContext());

        chipGroupMode = view.findViewById(R.id.chip_group_quiz_mode);
        chipGroupLength = view.findViewById(R.id.chip_group_quiz_length);
        spinnerCategory = view.findViewById(R.id.spinner_quiz_category);
        tvBestScore = view.findViewById(R.id.tv_quiz_best_score);
        tvTotalTaken = view.findViewById(R.id.tv_quiz_total_taken);
        tvHistoryEmpty = view.findViewById(R.id.tv_quiz_history_empty);
        RecyclerView rvHistory = view.findViewById(R.id.rv_quiz_history);

        historyAdapter = new QuizHistoryAdapter();
        rvHistory.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvHistory.setAdapter(historyAdapter);

        setupCategorySpinner();

        view.findViewById(R.id.btn_launch_quiz).setOnClickListener(v -> launchQuiz());
    }

    @Override
    public void onResume() {
        super.onResume();
        int totalTaken = repository.getTotalQuizCount();
        int bestPercent = repository.getBestQuizScorePercent();
        tvTotalTaken.setText(String.valueOf(totalTaken));
        tvBestScore.setText(bestPercent + "%");

        List<QuizAttempt> attempts = repository.getRecentQuizAttempts(15);
        historyAdapter.submitList(attempts);
        tvHistoryEmpty.setVisibility(attempts.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void setupCategorySpinner() {
        categories.clear();
        categories.add(new Category(-1L, "All Categories", "அனைத்தும்", "all"));
        categories.addAll(repository.getCategories());

        ArrayAdapter<Category> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
    }

    private void launchQuiz() {
        String mode = QuizGenerator.MODE_TA_TO_EN;
        int modeId = chipGroupMode.getCheckedChipId();
        if (modeId == R.id.chip_mode_en_ta) {
            mode = QuizGenerator.MODE_EN_TO_TA;
        } else if (modeId == R.id.chip_mode_mixed) {
            mode = QuizGenerator.MODE_MIXED;
        } else if (modeId == R.id.chip_mode_missing) {
            mode = QuizGenerator.MODE_MISSING_WORD;
        }

        int questionCount = chipGroupLength.getCheckedChipId() == R.id.chip_len_10 ? 10 : 5;
        int pos = spinnerCategory.getSelectedItemPosition();
        long categoryId = (pos >= 0 && pos < categories.size()) ? categories.get(pos).getId() : -1L;

        Intent intent = new Intent(requireContext(), QuizActivity.class);
        intent.putExtra(QuizActivity.EXTRA_MODE, mode);
        intent.putExtra(QuizActivity.EXTRA_COUNT, questionCount);
        intent.putExtra(QuizActivity.EXTRA_CATEGORY_ID, categoryId);
        startActivity(intent);
    }
}
