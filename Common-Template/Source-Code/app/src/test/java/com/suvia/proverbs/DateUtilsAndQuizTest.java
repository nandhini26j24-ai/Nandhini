package com.suvia.proverbs;

import com.suvia.proverbs.database.QuizQuestionBank;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.models.QuizQuestion;
import com.suvia.proverbs.utils.DateUtils;
import com.suvia.proverbs.utils.QuizGenerator;

import org.junit.Test;

import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

public class DateUtilsAndQuizTest {

    @Test
    public void dayOfYearIndex_sameThroughoutDayAndChangesNextDay() {
        Calendar morning = Calendar.getInstance();
        morning.set(2026, Calendar.DECEMBER, 30, 8, 0, 0);

        Calendar evening = Calendar.getInstance();
        evening.set(2026, Calendar.DECEMBER, 30, 22, 30, 0);

        Calendar nextDay = Calendar.getInstance();
        nextDay.set(2026, Calendar.DECEMBER, 31, 0, 5, 0);

        assertEquals(DateUtils.dayOfYearIndex(morning), DateUtils.dayOfYearIndex(evening));
        assertNotEquals(DateUtils.dayOfYearIndex(morning), DateUtils.dayOfYearIndex(nextDay));
    }

    @Test
    public void calculateStreak_consecutiveDays() {
        Calendar today = Calendar.getInstance();
        today.set(2026, Calendar.DECEMBER, 30);

        Set<String> dates = new HashSet<>(Arrays.asList(
                "2026-12-30",
                "2026-12-29",
                "2026-12-28",
                "2026-12-26"
        ));

        assertEquals(3, DateUtils.calculateStreak(dates, today));
    }

    @Test
    public void calculateStreak_startsYesterdayStillActive() {
        Calendar today = Calendar.getInstance();
        today.set(2026, Calendar.DECEMBER, 30);

        Set<String> dates = new HashSet<>(Arrays.asList(
                "2026-12-29",
                "2026-12-28"
        ));

        assertEquals(2, DateUtils.calculateStreak(dates, today));
    }

    @Test
    public void calculateStreak_gapResetsToZero() {
        Calendar today = Calendar.getInstance();
        today.set(2026, Calendar.DECEMBER, 30);

        Set<String> dates = new HashSet<>(Arrays.asList("2026-12-27"));
        assertEquals(0, DateUtils.calculateStreak(dates, today));
    }

    @Test
    public void quizGenerator_producesValidQuestions() {
        List<Proverb> sample = Arrays.asList(
                new Proverb(1, 1, "Wisdom", "அறிவு", "அறிவே ஆற்றல்", "Arive aatral",
                        "Knowledge is strength", "Knowledge is power", "Power of learning", "கல்வி வலிமை", "Ex", 1, false, false, false, 0),
                new Proverb(2, 1, "Wisdom", "அறிவு", "மின்னுவதெல்லாம் பொன்னல்ல", "Minnuvathellam ponnalla",
                        "Not all shine is gold", "All that glitters is not gold", "Appearances deceive", "வெளித்தோற்றம்", "Ex", 1, false, false, false, 0),
                new Proverb(3, 2, "Hard Work", "உழைப்பு", "சிறு துளி பெரு வெள்ளம்", "Siru thuli peru vellam",
                        "Small drops make a flood", "Little drops make the mighty ocean", "Small efforts add up", "சிறு முயற்சி", "Ex", 1, false, false, false, 0),
                new Proverb(4, 3, "Unity", "ஒற்றுமை", "ஒன்றுபட்டால் உண்டு வாழ்வு", "Ondrupattaal undu vaazhvu",
                        "United life thrives", "United we stand, divided we fall", "Unity brings strength", "ஒற்றுமை", "Ex", 1, false, false, false, 0)
        );

        List<QuizQuestion> questions = QuizGenerator.generate(
                sample, sample, QuizGenerator.MODE_MIXED, 4, new Random(42));

        assertEquals(4, questions.size());
        for (QuizQuestion q : questions) {
            assertEquals(4, q.getOptions().size());
            assertTrue(q.getCorrectIndex() >= 0 && q.getCorrectIndex() < 4);
        }
    }

    @Test
    public void quizQuestionBank_hasAtLeast30ValidFourOptionQuestions() {
        List<QuizQuestion> bank = QuizQuestionBank.getCuratedQuestions();
        assertTrue("Expected at least 30 quiz questions", bank.size() >= 30);
        for (QuizQuestion q : bank) {
            assertEquals(4, q.getOptions().size());
            assertTrue(q.getCorrectIndex() >= 0 && q.getCorrectIndex() < 4);
            assertTrue(q.getPromptText() != null && !q.getPromptText().trim().isEmpty());
            assertTrue(q.getExplanation() != null && !q.getExplanation().trim().isEmpty());
        }
    }
}
