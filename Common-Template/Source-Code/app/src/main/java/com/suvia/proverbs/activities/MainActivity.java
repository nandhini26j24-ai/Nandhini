package com.suvia.proverbs.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.suvia.proverbs.R;
import com.suvia.proverbs.fragments.ExploreFragment;
import com.suvia.proverbs.fragments.FavoritesFragment;
import com.suvia.proverbs.fragments.HomeFragment;
import com.suvia.proverbs.fragments.QuizFragment;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_OPEN_TAB = "extra_open_tab";

    private BottomNavigationView bottomNav;
    private boolean suppressNavListener = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(item -> {
            if (suppressNavListener) {
                return true;
            }
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                showFragment(new HomeFragment());
                return true;
            } else if (id == R.id.nav_explore) {
                showFragment(new ExploreFragment());
                return true;
            } else if (id == R.id.nav_quiz) {
                showFragment(new QuizFragment());
                return true;
            } else if (id == R.id.nav_saved) {
                showFragment(new FavoritesFragment());
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            int openTab = getIntent().getIntExtra(EXTRA_OPEN_TAB, R.id.nav_home);
            bottomNav.setSelectedItemId(openTab);
        }
    }

    @Override
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        int openTab = intent.getIntExtra(EXTRA_OPEN_TAB, -1);
        if (openTab != -1 && bottomNav != null) {
            bottomNav.setSelectedItemId(openTab);
        }
    }

    public void navigateToExplore(Long categoryId) {
        navigateToExplore(categoryId, null);
    }

    public void navigateToExplore(Long categoryId, String searchQuery) {
        ExploreFragment fragment = ExploreFragment.newInstance(
                categoryId == null ? -1L : categoryId,
                searchQuery
        );
        suppressNavListener = true;
        bottomNav.setSelectedItemId(R.id.nav_explore);
        suppressNavListener = false;
        showFragment(fragment);
    }

    public void navigateToFavorites() {
        bottomNav.setSelectedItemId(R.id.nav_saved);
    }

    public void navigateToQuiz() {
        bottomNav.setSelectedItemId(R.id.nav_quiz);
    }

    public void navigateToHome() {
        bottomNav.setSelectedItemId(R.id.nav_home);
    }

    private void showFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
