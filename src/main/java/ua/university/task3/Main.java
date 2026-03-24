package ua.university.task3;
import ua.university.task1.Event;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Event> events = new ArrayList<>(Arrays.asList(
                new Event("do homework", ZonedDateTime.now(), 15, "Kyiv", "Hone"),
                new Event("Workshop", ZonedDateTime.now(), 120, "Kyiv", "work"),
                new Event("Average Meeting", ZonedDateTime.now(), 45, "Kyiv", "meet")
        ));

        System.out.println("Original: " + events);
        Lambda.sortMethodRef(events);

        System.out.println("Sorted by duration: " + events);
    }
}
