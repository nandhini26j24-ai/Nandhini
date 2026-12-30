package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.CategoryProgress;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.models.QuizAttempt;
import com.suvia.proverbs.utils.DateUtils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProverbRepository {
    private static final String BASE_SELECT =
            "SELECT p." + SuviaDatabaseHelper.COL_PROV_ID + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID + ", "
                    + "c." + SuviaDatabaseHelper.COL_CAT_NAME_EN + ", "
                    + "c." + SuviaDatabaseHelper.COL_CAT_NAME_TA + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_TAMIL + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_TRANSLIT + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_LITERAL + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_EQUIVALENT + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_MEANING_EN + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_MEANING_TA + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_EXAMPLE + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_DIFFICULTY + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_FAVORITE + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_LEARNED + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_CUSTOM + ", "
                    + "p." + SuviaDatabaseHelper.COL_PROV_CREATED_AT
                    + " FROM " + SuviaDatabaseHelper.TABLE_PROVERBS + " p "
                    + "INNER JOIN " + SuviaDatabaseHelper.TABLE_CATEGORIES + " c "
                    + "ON p." + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID
                    + " = c." + SuviaDatabaseHelper.COL_CAT_ID;

    private final SuviaDatabaseHelper dbHelper;
    private final PreferencesManager prefs;

    public ProverbRepository(Context context) {
        this.dbHelper = SuviaDatabaseHelper.getInstance(context);
        this.prefs = new PreferencesManager(context);
    }

    public List<Category> getCategories() {
        List<Category> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_CATEGORIES,
                null, null, null, null, null,
                SuviaDatabaseHelper.COL_CAT_ID + " ASC")) {
            while (cursor.moveToNext()) {
                list.add(new Category(
                        cursor.getLong(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_CAT_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_CAT_NAME_EN)),
                        cursor.getString(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_CAT_NAME_TA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_CAT_ICON_KEY))
                ));
            }
        }
        return list;
    }

    public List<Proverb> getAllProverbs() {
        return queryProverbs(null, null, null, false);
    }

    public List<Proverb> getProverbs(String searchQuery, Long categoryId, String statusFilter) {
        return queryProverbs(searchQuery, categoryId, statusFilter, false);
    }

    public List<Proverb> getFavoriteProverbs() {
        List<Proverb> list = new ArrayList<>();
        String sql = "SELECT p." + SuviaDatabaseHelper.COL_PROV_ID + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID + ", "
                + "c." + SuviaDatabaseHelper.COL_CAT_NAME_EN + ", "
                + "c." + SuviaDatabaseHelper.COL_CAT_NAME_TA + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_TAMIL + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_TRANSLIT + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_LITERAL + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_EQUIVALENT + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_MEANING_EN + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_MEANING_TA + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_EXAMPLE + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_DIFFICULTY + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_FAVORITE + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_LEARNED + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_CUSTOM + ", "
                + "p." + SuviaDatabaseHelper.COL_PROV_CREATED_AT
                + " FROM " + SuviaDatabaseHelper.TABLE_PROVERBS + " p "
                + "INNER JOIN " + SuviaDatabaseHelper.TABLE_CATEGORIES + " c "
                + "ON p." + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID
                + " = c." + SuviaDatabaseHelper.COL_CAT_ID + " "
                + "INNER JOIN " + SuviaDatabaseHelper.TABLE_FAVORITES + " f "
                + "ON p." + SuviaDatabaseHelper.COL_PROV_ID
                + " = f." + SuviaDatabaseHelper.COL_FAV_PROVERB_ID
                + " ORDER BY f." + SuviaDatabaseHelper.COL_FAV_SAVED_AT + " DESC";
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(sql, null)) {
            while (cursor.moveToNext()) {
                list.add(readProverb(cursor));
            }
        }
        return list;
    }

    public Proverb getProverbById(long id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String sql = BASE_SELECT + " WHERE p." + SuviaDatabaseHelper.COL_PROV_ID + " = ?";
        try (Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(id)})) {
            if (cursor.moveToFirst()) {
                return readProverb(cursor);
            }
        }
        return null;
    }

    public Proverb getProverbOfTheDay() {
        String today = DateUtils.todayIso();
        String savedDate = prefs.getDailyProverbDate();
        long savedId = prefs.getDailyProverbId();

        if (today.equals(savedDate) && savedId > 0) {
            Proverb saved = getProverbById(savedId);
            if (saved != null) {
                return saved;
            }
        }

        List<Proverb> all = getAllProverbs();
        if (all.isEmpty()) {
            return null;
        }
        int index = Math.abs(DateUtils.dayOfYearIndex()) % all.size();
        Proverb chosen = all.get(index);
        if (chosen.getId() == savedId && all.size() > 1) {
            chosen = all.get((index + 1) % all.size());
        }
        prefs.setDailyProverb(today, chosen.getId());
        return chosen;
    }

    public Proverb getRandomProverb(long excludeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String sql = BASE_SELECT
                + " WHERE p." + SuviaDatabaseHelper.COL_PROV_ID + " != ?"
                + " ORDER BY RANDOM() LIMIT 1";
        try (Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(excludeId)})) {
            if (cursor.moveToFirst()) {
                return readProverb(cursor);
            }
        }
        List<Proverb> all = getAllProverbs();
        return all.isEmpty() ? null : all.get(0);
    }

    public long getAdjacentProverbId(long currentId, boolean next) {
        return getAdjacentProverbId(currentId, null, next);
    }

    public long getAdjacentProverbId(long currentId, Long categoryId, boolean next) {
        List<Proverb> list = (categoryId != null && categoryId > 0)
                ? getProverbs(null, categoryId, "ALL")
                : getAllProverbs();
        if (list.isEmpty()) {
            return currentId;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == currentId) {
                int target = next
                        ? (i + 1) % list.size()
                        : (i - 1 + list.size()) % list.size();
                return list.get(target).getId();
            }
        }
        return list.get(0).getId();
    }

    private List<Proverb> queryProverbs(
            String searchQuery,
            Long categoryId,
            String statusFilter,
            boolean favoritesOnly
    ) {
        List<Proverb> list = new ArrayList<>();
        StringBuilder where = new StringBuilder(" WHERE 1=1");
        List<String> args = new ArrayList<>();

        if (categoryId != null && categoryId > 0) {
            where.append(" AND p.").append(SuviaDatabaseHelper.COL_PROV_CATEGORY_ID).append(" = ?");
            args.add(String.valueOf(categoryId));
        }
        if (favoritesOnly) {
            where.append(" AND p.").append(SuviaDatabaseHelper.COL_PROV_FAVORITE).append(" = 1");
        }
        if ("LEARNED".equals(statusFilter)) {
            where.append(" AND p.").append(SuviaDatabaseHelper.COL_PROV_LEARNED).append(" = 1");
        } else if ("UNLEARNED".equals(statusFilter)) {
            where.append(" AND p.").append(SuviaDatabaseHelper.COL_PROV_LEARNED).append(" = 0");
        }
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String like = "%" + searchQuery.trim() + "%";
            where.append(" AND (p.").append(SuviaDatabaseHelper.COL_PROV_TAMIL).append(" LIKE ?")
                    .append(" OR p.").append(SuviaDatabaseHelper.COL_PROV_TRANSLIT).append(" LIKE ?")
                    .append(" OR p.").append(SuviaDatabaseHelper.COL_PROV_LITERAL).append(" LIKE ?")
                    .append(" OR p.").append(SuviaDatabaseHelper.COL_PROV_EQUIVALENT).append(" LIKE ?")
                    .append(" OR p.").append(SuviaDatabaseHelper.COL_PROV_MEANING_EN).append(" LIKE ?")
                    .append(" OR p.").append(SuviaDatabaseHelper.COL_PROV_MEANING_TA).append(" LIKE ?")
                    .append(" OR c.").append(SuviaDatabaseHelper.COL_CAT_NAME_EN).append(" LIKE ?")
                    .append(" OR c.").append(SuviaDatabaseHelper.COL_CAT_NAME_TA).append(" LIKE ?)");
            for (int i = 0; i < 8; i++) {
                args.add(like);
            }
        }

        String sql = BASE_SELECT + where + " ORDER BY p." + SuviaDatabaseHelper.COL_PROV_ID + " ASC";
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(sql, args.toArray(new String[0]))) {
            while (cursor.moveToNext()) {
                list.add(readProverb(cursor));
            }
        }
        return list;
    }

    public void setFavorite(long id, boolean favorite) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_PROV_FAVORITE, favorite ? 1 : 0);
        db.update(SuviaDatabaseHelper.TABLE_PROVERBS, values,
                SuviaDatabaseHelper.COL_PROV_ID + " = ?",
                new String[]{String.valueOf(id)});
        if (favorite) {
            ContentValues favValues = new ContentValues();
            favValues.put(SuviaDatabaseHelper.COL_FAV_PROVERB_ID, id);
            favValues.put(SuviaDatabaseHelper.COL_FAV_SAVED_AT, System.currentTimeMillis());
            db.insertWithOnConflict(SuviaDatabaseHelper.TABLE_FAVORITES, null,
                    favValues, SQLiteDatabase.CONFLICT_REPLACE);
        } else {
            db.delete(SuviaDatabaseHelper.TABLE_FAVORITES,
                    SuviaDatabaseHelper.COL_FAV_PROVERB_ID + " = ?",
                    new String[]{String.valueOf(id)});
        }
    }

    public void setLearned(long id, boolean learned) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_PROV_LEARNED, learned ? 1 : 0);
        db.update(SuviaDatabaseHelper.TABLE_PROVERBS, values,
                SuviaDatabaseHelper.COL_PROV_ID + " = ?",
                new String[]{String.valueOf(id)});
        if (learned) {
            incrementStudyLog(db, true, false);
        }
    }

    public long addCustomProverb(
            long categoryId,
            String tamilText,
            String transliteration,
            String literal,
            String equivalent,
            String meaningEn,
            String meaningTa,
            String exampleUsage,
            int difficulty
    ) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_PROV_CATEGORY_ID, categoryId);
        values.put(SuviaDatabaseHelper.COL_PROV_TAMIL, tamilText.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_TRANSLIT, transliteration.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_LITERAL, literal.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_EQUIVALENT, equivalent.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_MEANING_EN, meaningEn.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_MEANING_TA, meaningTa.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_EXAMPLE, exampleUsage.trim());
        values.put(SuviaDatabaseHelper.COL_PROV_DIFFICULTY, difficulty);
        values.put(SuviaDatabaseHelper.COL_PROV_FAVORITE, 1);
        values.put(SuviaDatabaseHelper.COL_PROV_LEARNED, 0);
        values.put(SuviaDatabaseHelper.COL_PROV_CUSTOM, 1);
        values.put(SuviaDatabaseHelper.COL_PROV_CREATED_AT, System.currentTimeMillis());
        long newId = db.insert(SuviaDatabaseHelper.TABLE_PROVERBS, null, values);
        if (newId > 0) {
            ContentValues favValues = new ContentValues();
            favValues.put(SuviaDatabaseHelper.COL_FAV_PROVERB_ID, newId);
            favValues.put(SuviaDatabaseHelper.COL_FAV_SAVED_AT, System.currentTimeMillis());
            db.insertWithOnConflict(SuviaDatabaseHelper.TABLE_FAVORITES, null,
                    favValues, SQLiteDatabase.CONFLICT_REPLACE);
        }
        return newId;
    }

    public int getTotalCount() {
        return queryCount("SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_PROVERBS);
    }

    public int getLearnedCount() {
        return queryCount("SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_PROVERBS
                + " WHERE " + SuviaDatabaseHelper.COL_PROV_LEARNED + " = 1");
    }

    public int getFavoriteCount() {
        return queryCount("SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_FAVORITES);
    }

    public List<CategoryProgress> getCategoryProgressList() {
        List<CategoryProgress> result = new ArrayList<>();
        List<Category> categories = getCategories();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        for (Category cat : categories) {
            int total = queryCountWithArg(db,
                    "SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_PROVERBS
                            + " WHERE " + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID + " = ?",
                    String.valueOf(cat.getId()));
            int learned = queryCountWithArg(db,
                    "SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_PROVERBS
                            + " WHERE " + SuviaDatabaseHelper.COL_PROV_CATEGORY_ID + " = ?"
                            + " AND " + SuviaDatabaseHelper.COL_PROV_LEARNED + " = 1",
                    String.valueOf(cat.getId()));
            result.add(new CategoryProgress(cat, learned, total));
        }
        return result;
    }

    public void recordQuizAttempt(String mode, Long categoryId, int score, int totalQuestions) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_QUIZ_MODE, mode);
        if (categoryId != null && categoryId > 0) {
            values.put(SuviaDatabaseHelper.COL_QUIZ_CATEGORY_ID, categoryId);
        }
        values.put(SuviaDatabaseHelper.COL_QUIZ_SCORE, score);
        values.put(SuviaDatabaseHelper.COL_QUIZ_TOTAL, totalQuestions);
        values.put(SuviaDatabaseHelper.COL_QUIZ_COMPLETED_AT, System.currentTimeMillis());
        db.insert(SuviaDatabaseHelper.TABLE_QUIZ_ATTEMPTS, null, values);
        incrementStudyLog(db, false, true);
    }

    public int getTotalQuizCount() {
        return queryCount("SELECT COUNT(*) FROM " + SuviaDatabaseHelper.TABLE_QUIZ_ATTEMPTS);
    }

    public int getBestQuizScorePercent() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String sql = "SELECT MAX(CAST(" + SuviaDatabaseHelper.COL_QUIZ_SCORE
                + " AS REAL) * 100.0 / " + SuviaDatabaseHelper.COL_QUIZ_TOTAL + ")"
                + " FROM " + SuviaDatabaseHelper.TABLE_QUIZ_ATTEMPTS
                + " WHERE " + SuviaDatabaseHelper.COL_QUIZ_TOTAL + " > 0";
        try (Cursor cursor = db.rawQuery(sql, null)) {
            if (cursor.moveToFirst() && !cursor.isNull(0)) {
                return Math.round(cursor.getFloat(0));
            }
        }
        return 0;
    }

    public List<QuizAttempt> getRecentQuizAttempts(int limit) {
        List<QuizAttempt> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_QUIZ_ATTEMPTS,
                null, null, null, null, null,
                SuviaDatabaseHelper.COL_QUIZ_COMPLETED_AT + " DESC",
                String.valueOf(limit))) {
            while (cursor.moveToNext()) {
                int catIdx = cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_CATEGORY_ID);
                Long catId = cursor.isNull(catIdx) ? null : cursor.getLong(catIdx);
                list.add(new QuizAttempt(
                        cursor.getLong(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_MODE)),
                        catId,
                        cursor.getInt(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_SCORE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_TOTAL)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(SuviaDatabaseHelper.COL_QUIZ_COMPLETED_AT))
                ));
            }
        }
        return list;
    }

    public int getCurrentStreak() {
        Set<String> dates = new HashSet<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_STUDY_LOG,
                new String[]{SuviaDatabaseHelper.COL_LOG_DATE},
                null, null, null, null, null)) {
            while (cursor.moveToNext()) {
                dates.add(cursor.getString(0));
            }
        }
        return DateUtils.calculateStreak(dates, Calendar.getInstance());
    }

    public void resetProgress() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_PROV_FAVORITE, 0);
        values.put(SuviaDatabaseHelper.COL_PROV_LEARNED, 0);
        db.update(SuviaDatabaseHelper.TABLE_PROVERBS, values, null, null);
        db.delete(SuviaDatabaseHelper.TABLE_FAVORITES, null, null);
        db.delete(SuviaDatabaseHelper.TABLE_QUIZ_ATTEMPTS, null, null);
        db.delete(SuviaDatabaseHelper.TABLE_STUDY_LOG, null, null);
    }

    private void incrementStudyLog(SQLiteDatabase db, boolean learnedInc, boolean quizInc) {
        String today = DateUtils.todayIso();
        int learned = 0;
        int quizzes = 0;
        boolean exists = false;
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_STUDY_LOG,
                new String[]{SuviaDatabaseHelper.COL_LOG_LEARNED, SuviaDatabaseHelper.COL_LOG_QUIZZES},
                SuviaDatabaseHelper.COL_LOG_DATE + " = ?",
                new String[]{today}, null, null, null)) {
            if (cursor.moveToFirst()) {
                exists = true;
                learned = cursor.getInt(0);
                quizzes = cursor.getInt(1);
            }
        }
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_LOG_DATE, today);
        values.put(SuviaDatabaseHelper.COL_LOG_LEARNED, learned + (learnedInc ? 1 : 0));
        values.put(SuviaDatabaseHelper.COL_LOG_QUIZZES, quizzes + (quizInc ? 1 : 0));
        if (exists) {
            db.update(SuviaDatabaseHelper.TABLE_STUDY_LOG, values,
                    SuviaDatabaseHelper.COL_LOG_DATE + " = ?", new String[]{today});
        } else {
            db.insert(SuviaDatabaseHelper.TABLE_STUDY_LOG, null, values);
        }
    }

    private int queryCount(String sql) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(sql, null)) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    private int queryCountWithArg(SQLiteDatabase db, String sql, String arg) {
        try (Cursor cursor = db.rawQuery(sql, new String[]{arg})) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    private Proverb readProverb(Cursor cursor) {
        return new Proverb(
                cursor.getLong(0),
                cursor.getLong(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getString(5),
                cursor.getString(6),
                cursor.getString(7),
                cursor.getString(8),
                cursor.getString(9),
                cursor.getString(10),
                cursor.getInt(11),
                cursor.getInt(12) == 1,
                cursor.getInt(13) == 1,
                cursor.getInt(14) == 1,
                cursor.getLong(15)
        );
    }
}
