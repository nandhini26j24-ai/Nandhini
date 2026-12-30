package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.database.PreferencesManager;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.CategoryProgress;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.activities.ProverbDetailActivity;
import com.suvia.proverbs.adapters.ProverbAdapter;

import java.util.List;

public class FavoritesFragment extends Fragment {
    private ProverbRepository repository;
    private PreferencesManager prefs;
    private ProverbAdapter adapter;
    private LinearLayout layoutCategoryProgress;
    private TextView tvSavedEmpty;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new ProverbRepository(requireContext());
        prefs = new PreferencesManager(requireContext());

        layoutCategoryProgress = view.findViewById(R.id.layout_category_progress);
        tvSavedEmpty = view.findViewById(R.id.tv_saved_empty);
        RecyclerView rvSaved = view.findViewById(R.id.rv_saved_proverbs);

        adapter = new ProverbAdapter(new ProverbAdapter.OnProverbClickListener() {
            @Override
            public void onProverbClick(Proverb proverb) {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, proverb.getId());
                startActivity(intent);
            }

            @Override
            public void onFavoriteToggle(Proverb proverb, int position) {
                boolean next = !proverb.isFavorite();
                repository.setFavorite(proverb.getId(), next);
                Toast.makeText(requireContext(),
                        next ? "Added to Favorites" : "Removed from Favorites",
                        Toast.LENGTH_SHORT).show();
                bindData();
            }
        });

        rvSaved.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvSaved.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        bindData();
    }

    private void bindData() {
        adapter.setDisplayPreferences(prefs.isShowTransliteration(), prefs.getFontScale());

        layoutCategoryProgress.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        List<CategoryProgress> progressList = repository.getCategoryProgressList();
        for (CategoryProgress cp : progressList) {
            View row = inflater.inflate(R.layout.item_category_progress, layoutCategoryProgress, false);
            TextView tvName = row.findViewById(R.id.tv_prog_name);
            TextView tvCount = row.findViewById(R.id.tv_prog_count);
            ProgressBar bar = row.findViewById(R.id.progress_bar_cat);
            tvName.setText(cp.getCategory().getNameEn() + " · " + cp.getCategory().getNameTa());
            tvCount.setText(cp.getLearnedCount() + "/" + cp.getTotalCount());
            bar.setProgress(cp.getPercent());
            layoutCategoryProgress.addView(row);
        }

        List<Proverb> favorites = repository.getFavoriteProverbs();
        adapter.submitList(favorites);
        tvSavedEmpty.setVisibility(favorites.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
