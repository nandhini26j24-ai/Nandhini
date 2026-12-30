package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.suvia.proverbs.R;
import com.suvia.proverbs.adapters.ProverbAdapter;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.activities.AddProverbActivity;
import com.suvia.proverbs.activities.ProverbDetailActivity;

import java.util.List;

public class ExploreFragment extends Fragment {
    private static final String ARG_CATEGORY_ID = "arg_category_id";
    private static final String ARG_SEARCH_QUERY = "arg_search_query";

    private ProverbRepository repository;
    private PreferencesManager prefs;
    private ProverbAdapter adapter;

    private TextInputEditText etSearch;
    private ChipGroup chipGroupCategories;
    private ChipGroup chipGroupStatus;
    private TextView tvCount;
    private TextView tvEmpty;

    private Long selectedCategoryId = null;
    private String selectedStatus = "ALL";
    private String searchQuery = "";

    public static ExploreFragment newInstance(long categoryId) {
        return newInstance(categoryId, null);
    }

    public static ExploreFragment newInstance(long categoryId, String searchQuery) {
        ExploreFragment fragment = new ExploreFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_CATEGORY_ID, categoryId);
        if (searchQuery != null) {
            args.putString(ARG_SEARCH_QUERY, searchQuery);
        }
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        return inflater.inflate(R.layout.fragment_explore, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new ProverbRepository(requireContext());
        prefs = new PreferencesManager(requireContext());

        if (getArguments() != null) {
            long catArg = getArguments().getLong(ARG_CATEGORY_ID, -1L);
            if (catArg > 0) {
                selectedCategoryId = catArg;
            }
            String initialQuery = getArguments().getString(ARG_SEARCH_QUERY);
            if (initialQuery != null && !initialQuery.trim().isEmpty()) {
                searchQuery = initialQuery.trim();
            }
        }

        etSearch = view.findViewById(R.id.et_search);
        if (!searchQuery.isEmpty()) {
            etSearch.setText(searchQuery);
        }
        chipGroupCategories = view.findViewById(R.id.chip_group_categories);
        chipGroupStatus = view.findViewById(R.id.chip_group_status);
        tvCount = view.findViewById(R.id.tv_proverb_count);
        tvEmpty = view.findViewById(R.id.tv_empty_explore);
        RecyclerView rvProverbs = view.findViewById(R.id.rv_proverbs);

        adapter = new ProverbAdapter(new ProverbAdapter.OnProverbClickListener() {
            @Override
            public void onProverbClick(Proverb proverb) {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, proverb.getId());
                if (selectedCategoryId != null && selectedCategoryId > 0) {
                    intent.putExtra(ProverbDetailActivity.EXTRA_CATEGORY_ID, selectedCategoryId);
                }
                startActivity(intent);
            }

            @Override
            public void onFavoriteToggle(Proverb proverb, int position) {
                boolean next = !proverb.isFavorite();
                repository.setFavorite(proverb.getId(), next);
                proverb.setFavorite(next);
                Toast.makeText(requireContext(),
                        next ? "Saved to Favorites" : "Removed from Favorites",
                        Toast.LENGTH_SHORT).show();
                if (position >= 0) {
                    adapter.notifyItemChanged(position);
                } else {
                    loadProverbs();
                }
            }
        });

        rvProverbs.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvProverbs.setAdapter(adapter);

        setupCategoryChips();
        setupStatusChips();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s == null ? "" : s.toString();
                loadProverbs();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        view.findViewById(R.id.fab_add_proverb).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), AddProverbActivity.class)));
    }

    @Override
    public void onResume() {
        super.onResume();
        adapter.setDisplayPreferences(prefs.isShowTransliteration(), prefs.getFontScale());
        loadProverbs();
    }

    private void setupCategoryChips() {
        chipGroupCategories.removeAllViews();

        Chip allChip = (Chip) LayoutInflater.from(requireContext())
                .inflate(R.layout.item_filter_chip, chipGroupCategories, false);
        allChip.setId(View.generateViewId());
        allChip.setCheckable(true);
        allChip.setText(R.string.filter_all);
        allChip.setChecked(selectedCategoryId == null);
        allChip.setOnClickListener(v -> {
            selectedCategoryId = null;
            loadProverbs();
        });
        chipGroupCategories.addView(allChip);

        List<Category> categories = repository.getCategories();
        for (Category cat : categories) {
            Chip chip = (Chip) LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_filter_chip, chipGroupCategories, false);
            chip.setId(View.generateViewId());
            chip.setCheckable(true);
            chip.setText(cat.getNameEn());
            chip.setChecked(selectedCategoryId != null && selectedCategoryId == cat.getId());
            chip.setOnClickListener(v -> {
                selectedCategoryId = cat.getId();
                loadProverbs();
            });
            chipGroupCategories.addView(chip);
        }
    }

    private void setupStatusChips() {
        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chip_status_learned)) {
                selectedStatus = "LEARNED";
            } else if (checkedIds.contains(R.id.chip_status_unlearned)) {
                selectedStatus = "UNLEARNED";
            } else {
                selectedStatus = "ALL";
            }
            loadProverbs();
        });
    }

    private void loadProverbs() {
        List<Proverb> list = repository.getProverbs(searchQuery, selectedCategoryId, selectedStatus);
        adapter.submitList(list);
        int count = list.size();
        String trimmed = searchQuery == null ? "" : searchQuery.trim();
        String label;
        if (!trimmed.isEmpty()) {
            label = "Found " + count + (count == 1 ? " proverb" : " proverbs")
                    + " for \"" + trimmed + "\"";
        } else {
            label = "Showing " + count + (count == 1 ? " proverb" : " proverbs");
        }
        if (selectedCategoryId != null && selectedCategoryId > 0 && !list.isEmpty()) {
            label += " in " + list.get(0).getCategoryNameEn();
        }
        tvCount.setText(label);
        if (list.isEmpty()) {
            if (!trimmed.isEmpty()) {
                tvEmpty.setText("No proverbs found for \"" + trimmed
                        + "\".\nTry another Tamil or English keyword.");
            } else {
                tvEmpty.setText(R.string.empty_proverbs);
            }
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }
}
