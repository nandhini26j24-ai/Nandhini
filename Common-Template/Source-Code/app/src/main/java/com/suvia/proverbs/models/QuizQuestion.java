package com.suvia.proverbs.models;

import java.util.List;

public class QuizQuestion {
    private final String promptLabel;
    private final String promptText;
    private final String promptSubtext;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;
    private final long proverbId;

    public QuizQuestion(
            String promptLabel,
            String promptText,
            String promptSubtext,
            List<String> options,
            int correctIndex,
            String explanation,
            long proverbId
    ) {
        this.promptLabel = promptLabel;
        this.promptText = promptText;
        this.promptSubtext = promptSubtext;
        this.options = options;
        this.correctIndex = correctIndex;
        this.explanation = explanation;
        this.proverbId = proverbId;
    }

    public String getPromptLabel() {
        return promptLabel;
    }

    public String getPromptText() {
        return promptText;
    }

    public String getPromptSubtext() {
        return promptSubtext;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }

    public long getProverbId() {
        return proverbId;
    }
}
