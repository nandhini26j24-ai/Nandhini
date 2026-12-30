# SUVIA SQLite Database Schema

- **Database file:** `suvia_proverbs.db` (version `3`)
- **Java Helper:** `com.suvia.proverbs.database.SuviaDatabaseHelper`
- **Repository:** `com.suvia.proverbs.database.ProverbRepository`
- **Seed Data:** `com.suvia.proverbs.database.ProverbSeedData` (100 unique Tamil–English proverbs across 8 categories, duplicate-safe)

## Tables

### 1. `categories`
Stores proverb categories in English and Tamil.
- `id` (`INTEGER PRIMARY KEY AUTOINCREMENT`)
- `name_en` (`TEXT NOT NULL UNIQUE`)
- `name_ta` (`TEXT NOT NULL`)
- `icon_key` (`TEXT NOT NULL`)

### 2. `proverbs`
Stores bilingual proverb records with meanings, examples, and learning state.
- `id` (`INTEGER PRIMARY KEY AUTOINCREMENT`)
- `category_id` (`INTEGER NOT NULL`, FK → `categories.id`)
- `tamil_text` (`TEXT NOT NULL`)
- `transliteration` (`TEXT NOT NULL`)
- `english_literal` (`TEXT NOT NULL`)
- `english_equivalent` (`TEXT NOT NULL`)
- `meaning_en` (`TEXT NOT NULL`)
- `meaning_ta` (`TEXT NOT NULL`)
- `example_usage` (`TEXT NOT NULL`)
- `difficulty` (`INTEGER NOT NULL DEFAULT 1`)
- `is_favorite` (`INTEGER NOT NULL DEFAULT 0`)
- `is_learned` (`INTEGER NOT NULL DEFAULT 0`)
- `is_custom` (`INTEGER NOT NULL DEFAULT 0`)
- `created_at` (`INTEGER NOT NULL`)

### 3. `favorites`
Dedicated bookmark table added in schema version `2` (kept in sync with `proverbs.is_favorite`).
- `proverb_id` (`INTEGER PRIMARY KEY`, FK → `proverbs.id ON DELETE CASCADE`)
- `saved_at` (`INTEGER NOT NULL`)

### 4. `quiz_attempts`
Stores completed quiz results.
- `id` (`INTEGER PRIMARY KEY AUTOINCREMENT`)
- `mode` (`TEXT NOT NULL` — `TA_TO_EN`, `EN_TO_TA`, `MIXED`)
- `category_id` (`INTEGER NULL`)
- `score` (`INTEGER NOT NULL`)
- `total_questions` (`INTEGER NOT NULL`)
- `completed_at` (`INTEGER NOT NULL`)

### 5. `study_log`
Tracks daily activity for the learning streak counter.
- `study_date` (`TEXT PRIMARY KEY`, `YYYY-MM-DD`)
- `proverbs_learned` (`INTEGER NOT NULL DEFAULT 0`)
- `quizzes_taken` (`INTEGER NOT NULL DEFAULT 0`)
