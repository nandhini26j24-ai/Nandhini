package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.suvia.proverbs.R;
import com.suvia.proverbs.adapters.CategoryAdapter;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.CategoryProgress;

import java.util.List;

public class CategoriesActivity extends AppCompatActivity {
    public static final String EXTRA_CATEGORY_ID = "extra_category_id";

    private ProverbRepository repository;
    private CategoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        repository = new ProverbRepository(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar_categories);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rvCategories = findViewById(R.id.rv_categories);
        rvCategories.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new CategoryAdapter(categoryProgress -> openCategoryProverbs(categoryProgress));
        rvCategories.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<CategoryProgress> progressList = repository.getCategoryProgressList();
        adapter.submitList(progressList);
    }

    private void openCategoryProverbs(CategoryProgress categoryProgress) {
        Intent result = new Intent();
        result.putExtra(EXTRA_CATEGORY_ID, categoryProgress.getCategory().getId());
        setResult(RESULT_OK, result);
        finish();
    }
}
