package com.suvia.proverbs.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.activities.CategoriesActivity;
import com.suvia.proverbs.activities.MainActivity;
import com.suvia.proverbs.activities.ProverbDetailActivity;
import com.suvia.proverbs.activities.SettingsActivity;

import java.util.List;

public class HomeFragment extends Fragment {
    private ProverbRepository repository;
    private PreferencesManager prefs;

    private TextView tvHeroTamil;
    private TextView tvHeroTranslit;
    private TextView tvHeroEnglish;
    private MaterialButton btnHeroFavorite;
    private MaterialButton btnHeroLearned;
    private TextView tvStatLearned;
    private TextView tvStatFavorites;
    private TextView tvStatStreak;
    private ChipGroup chipGroupCategories;

    private Proverb heroProverb;

    private final ActivityResultLauncher<Intent> categoriesLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    long categoryId = result.getData().getLongExtra(CategoriesActivity.EXTRA_CATEGORY_ID, -1L);
                    if (categoryId > 0 && getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).navigateToExplore(categoryId);
                    }
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new ProverbRepository(requireContext());
        prefs = new PreferencesManager(requireContext());

        tvHeroTamil = view.findViewById(R.id.tv_hero_tamil);
        tvHeroTranslit = view.findViewById(R.id.tv_hero_translit);
        tvHeroEnglish = view.findViewById(R.id.tv_hero_english);
        btnHeroFavorite = view.findViewById(R.id.btn_hero_favorite);
        btnHeroLearned = view.findViewById(R.id.btn_hero_learned);
        tvStatLearned = view.findViewById(R.id.tv_stat_learned);
        tvStatFavorites = view.findViewById(R.id.tv_stat_favorites);
        tvStatStreak = view.findViewById(R.id.tv_stat_streak);
        chipGroupCategories = view.findViewById(R.id.chip_group_home_categories);

        ImageButton btnSettings = view.findViewById(R.id.btn_settings);
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class)));

        TextInputEditText etHomeSearch = view.findViewById(R.id.et_home_search);
        etHomeSearch.setOnEditorActionListener((v, actionId, event) -> {
            boolean isEnterKey = event != null
                    && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                    && event.getAction() == KeyEvent.ACTION_DOWN;
            if (actionId == EditorInfo.IME_ACTION_SEARCH || isEnterKey) {
                InputMethodManager imm = (InputMethodManager) requireContext()
                        .getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                }
                String query = etHomeSearch.getText() == null ? "" : etHomeSearch.getText().toString().trim();
                etHomeSearch.setText("");
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).navigateToExplore(null, query);
                }
                return true;
            }
            return false;
        });

        View cardHero = view.findViewById(R.id.card_hero);
        cardHero.setOnClickListener(v -> {
            if (heroProverb != null) {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, heroProverb.getId());
                startActivity(intent);
            }
        });

        btnHeroFavorite.setOnClickListener(v -> {
            if (heroProverb != null) {
                boolean next = !heroProverb.isFavorite();
                repository.setFavorite(heroProverb.getId(), next);
                heroProverb.setFavorite(next);
                bindData();
            }
        });

        btnHeroLearned.setOnClickListener(v -> {
            if (heroProverb != null) {
                boolean next = !heroProverb.isLearned();
                repository.setLearned(heroProverb.getId(), next);
                heroProverb.setLearned(next);
                bindData();
            }
        });

        view.findViewById(R.id.btn_random_proverb).setOnClickListener(v -> {
            long excludeId = heroProverb != null ? heroProverb.getId() : -1L;
            Proverb randomProverb = repository.getRandomProverb(excludeId);
            if (randomProverb != null) {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, randomProverb.getId());
                startActivity(intent);
            }
        });

        view.findViewById(R.id.card_home_favorites).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToFavorites();
            }
        });

        view.findViewById(R.id.card_home_quiz).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToQuiz();
            }
        });

        view.findViewById(R.id.card_home_explore).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToExplore(null);
            }
        });

        view.findViewById(R.id.card_home_settings).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class)));

        view.findViewById(R.id.btn_view_all_categories).setOnClickListener(v ->
                categoriesLauncher.launch(new Intent(requireContext(), CategoriesActivity.class)));

        populateCategories();
    }

    @Override
    public void onResume() {
        super.onResume();
        bindData();
    }

    private void bindData() {
        float scale = prefs.getFontScale();
        tvHeroTamil.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f * scale);
        tvHeroEnglish.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f * scale);
        tvHeroTranslit.setVisibility(prefs.isShowTransliteration() ? View.VISIBLE : View.GONE);

        heroProverb = repository.getProverbOfTheDay();
        if (heroProverb != null) {
            tvHeroTamil.setText(heroProverb.getTamilText());
            tvHeroTranslit.setText(heroProverb.getTransliteration());
            tvHeroEnglish.setText(heroProverb.getEnglishEquivalent());
            btnHeroFavorite.setText(heroProverb.isFavorite()
                    ? R.string.action_favorited : R.string.action_favorite);
            btnHeroLearned.setText(heroProverb.isLearned()
                    ? R.string.action_learned : R.string.action_mark_learned);
        }

        int total = repository.getTotalCount();
        int learned = repository.getLearnedCount();
        int favorites = repository.getFavoriteCount();
        int streak = repository.getCurrentStreak();

        tvStatLearned.setText(learned + "/" + total);
        tvStatFavorites.setText(String.valueOf(favorites));
        tvStatStreak.setText(String.valueOf(streak));
    }

    private void populateCategories() {
        chipGroupCategories.removeAllViews();
        List<Category> categories = repository.getCategories();
        for (Category cat : categories) {
            Chip chip = new Chip(requireContext());
            chip.setText(cat.getNameEn() + " · " + cat.getNameTa());
            chip.setOnClickListener(v -> {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).navigateToExplore(cat.getId());
                }
            });
            chipGroupCategories.addView(chip);
        }
    }
}
