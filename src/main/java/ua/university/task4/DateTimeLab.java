package ua.university.task4;
import ua.university.task1.Event;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DateTimeLab {

    public static Instant toInstant(Event e) {
        return e.getStart().toInstant();
    }
    public static long minutesBetween(Event a, Event b) {
        Duration duration = Duration.between(a.getStart(), b.getStart());
        return Math.abs(duration.toMinutes());
    }

    public static ZonedDateTime startInZone(Event e, String zoneId) {
        return e.getStart().withZoneSameInstant(ZoneId.of(zoneId));
    }
}