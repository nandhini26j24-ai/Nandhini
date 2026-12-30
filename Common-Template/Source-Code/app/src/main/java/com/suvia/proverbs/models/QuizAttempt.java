package com.suvia.proverbs.models;

public class QuizAttempt {
    private final long id;
    private final String mode;
    private final Long categoryId;
    private final int score;
    private final int totalQuestions;
    private final long completedAt;

    public QuizAttempt(
            long id,
            String mode,
            Long categoryId,
            int score,
            int totalQuestions,
            long completedAt
    ) {
        this.id = id;
        this.mode = mode;
        this.categoryId = categoryId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.completedAt = completedAt;
    }

    public long getId() {
        return id;
    }

    public String getMode() {
        return mode;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public long getCompletedAt() {
        return completedAt;
    }

    public int getPercent() {
        if (totalQuestions == 0) {
            return 0;
        }
        return Math.round((score * 100f) / totalQuestions);
    }

    public String getModeLabel() {
        if ("TA_TO_EN".equals(mode)) {
            return "Tamil → English";
        } else if ("EN_TO_TA".equals(mode)) {
            return "English → Tamil";
        }
        return "Mixed";
    }
}
