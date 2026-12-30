package com.suvia.proverbs.utils;

import com.suvia.proverbs.database.QuizQuestionBank;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.models.QuizQuestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class QuizGenerator {
    public static final String MODE_TA_TO_EN = "TA_TO_EN";
    public static final String MODE_EN_TO_TA = "EN_TO_TA";
    public static final String MODE_MIXED = "MIXED";
    public static final String MODE_MISSING_WORD = "MISSING_WORD";

    private QuizGenerator() {
    }

    public static List<QuizQuestion> generate(
            List<Proverb> pool,
            List<Proverb> allProverbs,
            String mode,
            int requestedCount,
            Random random
    ) {
        if (MODE_MISSING_WORD.equals(mode)) {
            List<QuizQuestion> bank = new ArrayList<>();
            for (QuizQuestion item : QuizQuestionBank.getCuratedQuestions()) {
                if (item.getPromptLabel().startsWith("Missing Word")) {
                    bank.add(item);
                }
            }
            Collections.shuffle(bank, random);
            int count = Math.min(requestedCount, bank.size());
            return new ArrayList<>(bank.subList(0, count));
        }
        if (pool == null || pool.isEmpty() || allProverbs == null || allProverbs.size() < 2) {
            return Collections.emptyList();
        }
        List<Proverb> shuffled = new ArrayList<>(pool);
        Collections.shuffle(shuffled, random);
        int count = Math.min(requestedCount, shuffled.size());
        List<QuizQuestion> questions = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Proverb target = shuffled.get(i);
            String effectiveMode = mode;
            if (MODE_MIXED.equals(mode)) {
                effectiveMode = (i % 2 == 0) ? MODE_TA_TO_EN : MODE_EN_TO_TA;
            }

            List<Proverb> distractors = pickDistractors(target, allProverbs, 3, random);
            List<String> options = new ArrayList<>();
            String promptLabel;
            String promptText;
            String promptSubtext;
            String correctAnswer;

            if (MODE_EN_TO_TA.equals(effectiveMode)) {
                promptLabel = "Choose the matching Tamil proverb";
                promptText = target.getEnglishEquivalent();
                promptSubtext = target.getMeaningEn();
                correctAnswer = target.getTamilText();
                options.add(correctAnswer);
                for (Proverb d : distractors) {
                    options.add(d.getTamilText());
                }
            } else {
                promptLabel = "Choose the matching English equivalent";
                promptText = target.getTamilText();
                promptSubtext = target.getTransliteration();
                correctAnswer = target.getEnglishEquivalent();
                options.add(correctAnswer);
                for (Proverb d : distractors) {
                    options.add(d.getEnglishEquivalent());
                }
            }

            Collections.shuffle(options, random);
            int correctIndex = options.indexOf(correctAnswer);
            String explanation = target.getTamilText()
                    + " — " + target.getEnglishEquivalent()
                    + "\n" + target.getMeaningEn();

            questions.add(new QuizQuestion(
                    promptLabel,
                    promptText,
                    promptSubtext,
                    options,
                    correctIndex,
                    explanation,
                    target.getId()
            ));
        }
        return questions;
    }

    private static List<Proverb> pickDistractors(
            Proverb target,
            List<Proverb> allProverbs,
            int maxCount,
            Random random
    ) {
        List<Proverb> candidates = new ArrayList<>();
        for (Proverb p : allProverbs) {
            if (p.getId() != target.getId()
                    && !p.getEnglishEquivalent().equalsIgnoreCase(target.getEnglishEquivalent())
                    && !p.getTamilText().equals(target.getTamilText())) {
                candidates.add(p);
            }
        }
        Collections.shuffle(candidates, random);
        if (candidates.size() <= maxCount) {
            return candidates;
        }
        return new ArrayList<>(candidates.subList(0, maxCount));
    }
}
