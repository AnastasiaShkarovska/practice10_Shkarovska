package ua.university.task3;
import ua.university.task1.Event;
import java.util.Comparator;
import java.util.List;

public class Lambda {
    // Анонімний клас
    public static void sortAnonymous(List<Event> events) {
        events.sort(new Comparator<Event>() {
            @Override
            public int compare(Event e1, Event e2) {
                return Integer.compare(e1.getDurationMinutes(), e2.getDurationMinutes());
            }
        });
    }

    // Лямбда
    public static void sortLambda(List<Event> events) {
        events.sort((e1, e2) -> Integer.compare(e1.getDurationMinutes(), e2.getDurationMinutes()));
    }

    public static void sortMethodRef(List<Event> events) {
        events.sort(Comparator.comparingInt(Event::getDurationMinutes));
    }
}
