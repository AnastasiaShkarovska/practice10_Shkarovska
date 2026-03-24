package ua.university.task1;

import java.time.ZonedDateTime;
import java.time.ZoneId;

public class Main {
    public static void main(String[] args) {
        Event event1 = new Event(
                "Java Time Basics",
                ZonedDateTime.now(ZoneId.of("Europe/Kyiv")),  60,
                "Europe/Kyiv",
                "Development" );

        Event event2 = new Event(
                "Functional Interfaces Task",
                ZonedDateTime.now(ZoneId.of("UTC")).plusHours(2),  90,
                "UTC",
                "Design"
        );

        Event event3 = new Event(
                "Speech",
                ZonedDateTime.now(ZoneId.of("America/New_York")),  45,
                "America/New_York",
                "General"
        );

        System.out.println("Schedule:");
        System.out.println(event1);
        System.out.println(event2);
        System.out.println(event3);
    }
}