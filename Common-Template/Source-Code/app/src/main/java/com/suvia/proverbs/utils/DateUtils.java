package com.suvia.proverbs.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Set;

public final class DateUtils {
    private DateUtils() {
    }

    public static String todayIso() {
        return formatIso(new Date());
    }

    public static String formatIso(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        return sdf.format(date);
    }

    public static String formatDisplay(long epochMillis) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
        return sdf.format(new Date(epochMillis));
    }

    public static int dayOfYearIndex() {
        return dayOfYearIndex(Calendar.getInstance());
    }

    public static int dayOfYearIndex(Calendar cal) {
        return cal.get(Calendar.DAY_OF_YEAR) + cal.get(Calendar.YEAR) * 366;
    }

    public static int calculateStreak(Set<String> studyDates, Calendar today) {
        if (studyDates == null || studyDates.isEmpty()) {
            return 0;
        }
        Calendar cursor = (Calendar) today.clone();
        String todayStr = formatIso(cursor.getTime());
        if (!studyDates.contains(todayStr)) {
            cursor.add(Calendar.DAY_OF_YEAR, -1);
            String yesterdayStr = formatIso(cursor.getTime());
            if (!studyDates.contains(yesterdayStr)) {
                return 0;
            }
        }
        int streak = 0;
        while (studyDates.contains(formatIso(cursor.getTime()))) {
            streak++;
            cursor.add(Calendar.DAY_OF_YEAR, -1);
        }
        return streak;
    }
}
