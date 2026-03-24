package ua.university.task2;
import ua.university.task1.Event;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Event> schedule = Arrays.asList(
                new Event("Morning routine ", ZonedDateTime.now().withHour(9).withMinute(0), 45, "Kyiv", "Rout"),
                new Event("Homework ", ZonedDateTime.now().withHour(10).withMinute(0), 120, "Kyiv", "Work"),
                new Event("Call mom ", ZonedDateTime.now().withHour(11).withMinute(0), 60, "Kyiv", "Call"),
                new Event("Late Social ", ZonedDateTime.now().withHour(18).withMinute(0), 60, "Kyiv", "Social")
        );

        // подія до 12:00
        Predicate<Event> isMorning = e -> e.getStart().getHour() < 12;

        // "Social"
        Predicate<Event> isSocial = e -> e.getTrack().equalsIgnoreCase(" Social");

        // Ранкові події НЕ Social
        Predicate<Event> morningWorkFilter = isMorning.and(isSocial.negate());

        List<Event> workEvents = Task2.pick(schedule, morningWorkFilter);

        System.out.println("Morning Work Schedule:");
        List<String> workLabels = Task2.labels(workEvents, Event::label);
        Task2.notifyAll(workEvents, e -> System.out.println("Reminder: " + e.label()));

        Event urgentEvent = Task2.create(() ->
                new Event("Fix", ZonedDateTime.now(), 15, "Kyiv", "Hotfix")
        );
        System.out.println("urgent event: " + urgentEvent.label());

        Task2.findConflicts(schedule);
    }
}
