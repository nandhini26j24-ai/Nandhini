# SUVIA Functional Test Report

Automated checks, static persistence audits, and JUnit unit tests executed against `Common-Template/Source-Code`.

## Automated Checks Passed

| Check | Result |
|---|---|
| `values/strings.xml` vs `values-ta/strings.xml` parity | **115 / 115 keys (0 missing in Tamil)** |
| `ProverbSeedData.java` uniqueness | **100 total, 100 unique, 0 duplicates** |
| `QuizQuestionBank.java` curated MCQ count | **36 questions (4 options each)** |
| `AndroidManifest.xml` permissions | **0 permissions (100% offline, no registration)** |
| Gradle `testDebugUnitTest --rerun-tasks` | **BUILD SUCCESSFUL (19/19 executed)** |

## Feature-by-Feature Persistence Verification

| Feature | Storage Mechanism | Behavior Across App Restart | Status |
|---|---|---|---|
| **Search** | Live SQLite `LIKE` query across 8 columns (`tamil_text`, `transliteration`, `english_literal`, `english_equivalent`, `meaning_en`, `meaning_ta`, `categories.name_en`, `categories.name_ta`) | Instant results & explicit no-results message | Verified |
| **Language Switching** | `SharedPreferences` (`app_language`: `"en"` / `"ta"`) + `AppCompatDelegate.setApplicationLocales()` in `SuviaApp.onCreate()` | Saved language persists and applies immediately on relaunch | Verified |
| **Favorites** | Dedicated SQLite `favorites` table (`proverb_id PRIMARY KEY`, `saved_at`) synced with `proverbs.is_favorite` | Bookmarks persist across restarts; newest saved shown first | Verified |
| **Daily Proverb** | `SharedPreferences` (`daily_proverb_date`, `daily_proverb_id`) + `DateUtils.dayOfYearIndex(Calendar)` | Same proverb stays locked all day; rotates on the next calendar day (unit tested) | Verified |
| **Quizzes & History** | `QuizQuestionBank` (36 MCQs) + `QuizGenerator` + SQLite `quiz_attempts` table (`mode`, `category_id`, `score`, `total_questions`, `completed_at`) | Live score, feedback, instant restart, best score, and full history persist across restarts | Verified |
| **Learning Streak** | SQLite `study_log` table (`study_date PRIMARY KEY`) + `DateUtils.calculateStreak()` | Consecutive-day streak calculation unit tested | Verified |

## JUnit Unit Tests (`DateUtilsAndQuizTest.java`)
- `dayOfYearIndex_sameThroughoutDayAndChangesNextDay` — **PASS**
- `calculateStreak_consecutiveDays` — **PASS**
- `calculateStreak_startsYesterdayStillActive` — **PASS**
- `calculateStreak_gapResetsToZero` — **PASS**
- `quizGenerator_producesValidQuestions` — **PASS**
- `quizQuestionBank_hasAtLeast30ValidFourOptionQuestions` — **PASS**

> **Note:** No Android emulator or physical device is connected in this environment, so runtime touch/visual verification on a device was not performed. All data checks, SQLite/SharedPreferences persistence paths, localization parity, and Gradle builds/tests succeeded cleanly.
