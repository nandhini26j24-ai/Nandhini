package com.suvia.proverbs.models;

public class Proverb {
    private final long id;
    private final long categoryId;
    private final String categoryNameEn;
    private final String categoryNameTa;
    private final String tamilText;
    private final String transliteration;
    private final String englishLiteral;
    private final String englishEquivalent;
    private final String meaningEn;
    private final String meaningTa;
    private final String exampleUsage;
    private final int difficulty;
    private boolean favorite;
    private boolean learned;
    private final boolean custom;
    private final long createdAt;

    public Proverb(
            long id,
            long categoryId,
            String categoryNameEn,
            String categoryNameTa,
            String tamilText,
            String transliteration,
            String englishLiteral,
            String englishEquivalent,
            String meaningEn,
            String meaningTa,
            String exampleUsage,
            int difficulty,
            boolean favorite,
            boolean learned,
            boolean custom,
            long createdAt
    ) {
        this.id = id;
        this.categoryId = categoryId;
        this.categoryNameEn = categoryNameEn;
        this.categoryNameTa = categoryNameTa;
        this.tamilText = tamilText;
        this.transliteration = transliteration;
        this.englishLiteral = englishLiteral;
        this.englishEquivalent = englishEquivalent;
        this.meaningEn = meaningEn;
        this.meaningTa = meaningTa;
        this.exampleUsage = exampleUsage;
        this.difficulty = difficulty;
        this.favorite = favorite;
        this.learned = learned;
        this.custom = custom;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public String getCategoryNameEn() {
        return categoryNameEn;
    }

    public String getCategoryNameTa() {
        return categoryNameTa;
    }

    public String getTamilText() {
        return tamilText;
    }

    public String getTransliteration() {
        return transliteration;
    }

    public String getEnglishLiteral() {
        return englishLiteral;
    }

    public String getEnglishEquivalent() {
        return englishEquivalent;
    }

    public String getMeaningEn() {
        return meaningEn;
    }

    public String getMeaningTa() {
        return meaningTa;
    }

    public String getExampleUsage() {
        return exampleUsage;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public boolean isLearned() {
        return learned;
    }

    public void setLearned(boolean learned) {
        this.learned = learned;
    }

    public boolean isCustom() {
        return custom;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getDifficultyLabel() {
        if (difficulty == 1) {
            return "Beginner";
        } else if (difficulty == 2) {
            return "Intermediate";
        }
        return "Advanced";
    }
}
