package com.example.restartcountdown;

import java.time.Duration;
import java.time.ZonedDateTime;

final class DailyWindow {
    private DailyWindow() {}

    static int remainingSeconds(ZonedDateTime now, ZonedDateTime start, int duration) {
        ZonedDateTime end = start.plusSeconds(duration);
        if (now.isBefore(start) || !now.isBefore(end)) return 0;
        Duration remaining = Duration.between(now, end);
        return Math.toIntExact(remaining.getSeconds() + (remaining.getNano() == 0 ? 0 : 1));
    }
}
