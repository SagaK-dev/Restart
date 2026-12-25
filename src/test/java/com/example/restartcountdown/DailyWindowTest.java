package com.example.restartcountdown;

import java.time.ZonedDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DailyWindowTest {
    private final ZonedDateTime start = ZonedDateTime.parse("2026-12-25T02:45:00+09:00[Asia/Tokyo]");

    @Test void lateStartOnlyUsesRemainingTime() {
        assertEquals(900, DailyWindow.remainingSeconds(start, start, 900));
        assertEquals(600, DailyWindow.remainingSeconds(start.plusMinutes(5), start, 900));
        assertEquals(1, DailyWindow.remainingSeconds(start.plusSeconds(899).plusNanos(999_999_999), start, 900));
    }

    @Test void earlyOrMissedWindowReturnsZero() {
        assertEquals(0, DailyWindow.remainingSeconds(start.minusSeconds(1), start, 900));
        assertEquals(0, DailyWindow.remainingSeconds(start.plusSeconds(900), start, 900));
        assertEquals(0, DailyWindow.remainingSeconds(start.plusHours(12), start, 900));
    }

    @Test void windowAcrossMidnight() {
        var late = start.withHour(23).withMinute(55);
        assertEquals(300, DailyWindow.remainingSeconds(late.plusMinutes(10), late, 900));
    }
}
