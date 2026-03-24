package ua.university.task4;

import ua.university.task1.Event;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        Event devEvent = new Event("Workshop",
                ZonedDateTime.now(ZoneId.of("Europe/Kyiv")), 120, "Europe/Kyiv", "work");

        Event salesEvent = new Event("Call",
                ZonedDateTime.now(ZoneId.of("Europe/Kyiv")).plusHours(3), 30, "Europe/Kyiv", "call");

        System.out.println("UTC Instant: " + DateTimeLab.toInstant(devEvent));

        long diff = DateTimeLab.minutesBetween(devEvent, salesEvent);
        System.out.println("Minutes between events: " + diff);

        ZonedDateTime nyTime = DateTimeLab.startInZone(devEvent, "America/New_York");
        System.out.println("Start time in New York: " + nyTime);
    }
}