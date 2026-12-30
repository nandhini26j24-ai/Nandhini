package com.suvia.proverbs.models;

public class CategoryProgress {
    private final Category category;
    private final int learnedCount;
    private final int totalCount;

    public CategoryProgress(Category category, int learnedCount, int totalCount) {
        this.category = category;
        this.learnedCount = learnedCount;
        this.totalCount = totalCount;
    }

    public Category getCategory() {
        return category;
    }

    public int getLearnedCount() {
        return learnedCount;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public int getPercent() {
        if (totalCount == 0) {
            return 0;
        }
        return Math.round((learnedCount * 100f) / totalCount);
    }
}
