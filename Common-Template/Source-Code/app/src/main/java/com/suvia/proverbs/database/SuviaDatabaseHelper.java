package com.suvia.proverbs.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SuviaDatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "suvia_proverbs.db";
    public static final int DATABASE_VERSION = 3;

    // categories table
    public static final String TABLE_CATEGORIES = "categories";
    public static final String COL_CAT_ID = "id";
    public static final String COL_CAT_NAME_EN = "name_en";
    public static final String COL_CAT_NAME_TA = "name_ta";
    public static final String COL_CAT_ICON_KEY = "icon_key";

    // proverbs table
    public static final String TABLE_PROVERBS = "proverbs";
    public static final String COL_PROV_ID = "id";
    public static final String COL_PROV_CATEGORY_ID = "category_id";
    public static final String COL_PROV_TAMIL = "tamil_text";
    public static final String COL_PROV_TRANSLIT = "transliteration";
    public static final String COL_PROV_LITERAL = "english_literal";
    public static final String COL_PROV_EQUIVALENT = "english_equivalent";
    public static final String COL_PROV_MEANING_EN = "meaning_en";
    public static final String COL_PROV_MEANING_TA = "meaning_ta";
    public static final String COL_PROV_EXAMPLE = "example_usage";
    public static final String COL_PROV_DIFFICULTY = "difficulty";
    public static final String COL_PROV_FAVORITE = "is_favorite";
    public static final String COL_PROV_LEARNED = "is_learned";
    public static final String COL_PROV_CUSTOM = "is_custom";
    public static final String COL_PROV_CREATED_AT = "created_at";

    // quiz_attempts table
    public static final String TABLE_QUIZ_ATTEMPTS = "quiz_attempts";
    public static final String COL_QUIZ_ID = "id";
    public static final String COL_QUIZ_MODE = "mode";
    public static final String COL_QUIZ_CATEGORY_ID = "category_id";
    public static final String COL_QUIZ_SCORE = "score";
    public static final String COL_QUIZ_TOTAL = "total_questions";
    public static final String COL_QUIZ_COMPLETED_AT = "completed_at";

    // favorites table
    public static final String TABLE_FAVORITES = "favorites";
    public static final String COL_FAV_PROVERB_ID = "proverb_id";
    public static final String COL_FAV_SAVED_AT = "saved_at";

    // study_log table
    public static final String TABLE_STUDY_LOG = "study_log";
    public static final String COL_LOG_DATE = "study_date";
    public static final String COL_LOG_LEARNED = "proverbs_learned";
    public static final String COL_LOG_QUIZZES = "quizzes_taken";

    private static SuviaDatabaseHelper instance;

    public static synchronized SuviaDatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new SuviaDatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private SuviaDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_CATEGORIES + " ("
                + COL_CAT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_CAT_NAME_EN + " TEXT NOT NULL UNIQUE, "
                + COL_CAT_NAME_TA + " TEXT NOT NULL, "
                + COL_CAT_ICON_KEY + " TEXT NOT NULL"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_PROVERBS + " ("
                + COL_PROV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PROV_CATEGORY_ID + " INTEGER NOT NULL, "
                + COL_PROV_TAMIL + " TEXT NOT NULL, "
                + COL_PROV_TRANSLIT + " TEXT NOT NULL, "
                + COL_PROV_LITERAL + " TEXT NOT NULL, "
                + COL_PROV_EQUIVALENT + " TEXT NOT NULL, "
                + COL_PROV_MEANING_EN + " TEXT NOT NULL, "
                + COL_PROV_MEANING_TA + " TEXT NOT NULL, "
                + COL_PROV_EXAMPLE + " TEXT NOT NULL, "
                + COL_PROV_DIFFICULTY + " INTEGER NOT NULL DEFAULT 1, "
                + COL_PROV_FAVORITE + " INTEGER NOT NULL DEFAULT 0, "
                + COL_PROV_LEARNED + " INTEGER NOT NULL DEFAULT 0, "
                + COL_PROV_CUSTOM + " INTEGER NOT NULL DEFAULT 0, "
                + COL_PROV_CREATED_AT + " INTEGER NOT NULL, "
                + "FOREIGN KEY(" + COL_PROV_CATEGORY_ID + ") REFERENCES "
                + TABLE_CATEGORIES + "(" + COL_CAT_ID + ")"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_QUIZ_ATTEMPTS + " ("
                + COL_QUIZ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_QUIZ_MODE + " TEXT NOT NULL, "
                + COL_QUIZ_CATEGORY_ID + " INTEGER, "
                + COL_QUIZ_SCORE + " INTEGER NOT NULL, "
                + COL_QUIZ_TOTAL + " INTEGER NOT NULL, "
                + COL_QUIZ_COMPLETED_AT + " INTEGER NOT NULL"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_STUDY_LOG + " ("
                + COL_LOG_DATE + " TEXT PRIMARY KEY, "
                + COL_LOG_LEARNED + " INTEGER NOT NULL DEFAULT 0, "
                + COL_LOG_QUIZZES + " INTEGER NOT NULL DEFAULT 0"
                + ")");

        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_FAVORITES + " ("
                + COL_FAV_PROVERB_ID + " INTEGER PRIMARY KEY, "
                + COL_FAV_SAVED_AT + " INTEGER NOT NULL, "
                + "FOREIGN KEY(" + COL_FAV_PROVERB_ID + ") REFERENCES "
                + TABLE_PROVERBS + "(" + COL_PROV_ID + ") ON DELETE CASCADE"
                + ")");

        db.execSQL("CREATE INDEX IF NOT EXISTS idx_proverbs_category ON "
                + TABLE_PROVERBS + "(" + COL_PROV_CATEGORY_ID + ")");

        ProverbSeedData.seedDatabase(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_FAVORITES + " ("
                    + COL_FAV_PROVERB_ID + " INTEGER PRIMARY KEY, "
                    + COL_FAV_SAVED_AT + " INTEGER NOT NULL, "
                    + "FOREIGN KEY(" + COL_FAV_PROVERB_ID + ") REFERENCES "
                    + TABLE_PROVERBS + "(" + COL_PROV_ID + ") ON DELETE CASCADE"
                    + ")");
            db.execSQL("INSERT OR IGNORE INTO " + TABLE_FAVORITES
                    + " (" + COL_FAV_PROVERB_ID + ", " + COL_FAV_SAVED_AT + ") "
                    + "SELECT " + COL_PROV_ID + ", " + COL_PROV_CREATED_AT
                    + " FROM " + TABLE_PROVERBS
                    + " WHERE " + COL_PROV_FAVORITE + " = 1");
        }
        if (oldVersion < 3) {
            ProverbSeedData.seedAdditionalProverbs(db);
        }
    }
}
