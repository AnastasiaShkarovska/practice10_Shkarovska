package ua.university.task2;
import ua.university.task1.Event;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class Task2 {
    // pick
    public static List<Event> pick(List<Event> events, Predicate<Event> con) {
        List<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (con.test(e)) result.add(e);
        }
        return result;
    }

    //  labels
    public static List<String> labels(List<Event> events, Function<Event, String> o) {
        List<String> result = new ArrayList<>();
        for (Event e : events) {
            result.add(o.apply(e));
        }
        return result;
    }

    // notifyAll
    public static void notifyAll(List<Event> events, Consumer<Event> act) {
        for (Event e : events) {
            act.accept(e);
        }
    }

    // create
    public static Event create(Supplier<Event> f) {
        return f.get();
    }

    public static void findConflicts(List<Event> events) {
        System.out.println("Checking:");
        for (int i = 0; i < events.size(); i++) {
            for (int j = i + 1; j < events.size(); j++) {
                Event e1 = events.get(i);
                Event e2 = events.get(j);

                // в Instant
                Instant start1 = e1.getStart().toInstant();
                Instant end1 = e1.end().toInstant();
                Instant start2 = e2.getStart().toInstant();
                Instant end2 = e2.end().toInstant();

                if (start1.isBefore(end2) && start2.isBefore(end1)) {
                    System.out.printf("CONFLICT: " + e1.getTitle() + " overlaps with "+e2.getTitle());
                }
            }
        }
    }
}
