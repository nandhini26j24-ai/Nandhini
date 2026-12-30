package com.suvia.proverbs.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.ProverbRepository;
import com.suvia.proverbs.models.Category;

import java.util.List;

public class AddProverbActivity extends AppCompatActivity {
    private ProverbRepository repository;
    private List<Category> categories;

    private Spinner spinnerCategory;
    private TextInputEditText etTamil;
    private TextInputEditText etTranslit;
    private TextInputEditText etLiteral;
    private TextInputEditText etEquivalent;
    private TextInputEditText etMeaningEn;
    private TextInputEditText etMeaningTa;
    private TextInputEditText etExample;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_proverb);

        repository = new ProverbRepository(this);
        categories = repository.getCategories();

        MaterialToolbar toolbar = findViewById(R.id.toolbar_add);
        toolbar.setNavigationOnClickListener(v -> finish());

        spinnerCategory = findViewById(R.id.spinner_add_category);
        etTamil = findViewById(R.id.et_add_tamil);
        etTranslit = findViewById(R.id.et_add_translit);
        etLiteral = findViewById(R.id.et_add_literal);
        etEquivalent = findViewById(R.id.et_add_equivalent);
        etMeaningEn = findViewById(R.id.et_add_meaning_en);
        etMeaningTa = findViewById(R.id.et_add_meaning_ta);
        etExample = findViewById(R.id.et_add_example);

        ArrayAdapter<Category> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        findViewById(R.id.btn_save_proverb).setOnClickListener(v -> saveProverb());
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }

    private void saveProverb() {
        String tamil = textOf(etTamil);
        String translit = textOf(etTranslit);
        String literal = textOf(etLiteral);
        String equivalent = textOf(etEquivalent);
        String meaningEn = textOf(etMeaningEn);
        String meaningTa = textOf(etMeaningTa);
        String example = textOf(etExample);

        if (tamil.isEmpty() || translit.isEmpty() || literal.isEmpty()
                || equivalent.isEmpty() || meaningEn.isEmpty()) {
            Toast.makeText(this, R.string.fill_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int pos = spinnerCategory.getSelectedItemPosition();
        long catId = categories.get(Math.max(0, pos)).getId();
        repository.addCustomProverb(
                catId,
                tamil,
                translit,
                literal,
                equivalent,
                meaningEn,
                meaningTa.isEmpty() ? meaningEn : meaningTa,
                example.isEmpty() ? equivalent : example,
                1
        );
        Toast.makeText(this, R.string.proverb_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
