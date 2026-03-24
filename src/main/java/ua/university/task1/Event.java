package ua.university.task1;
import java.time.ZonedDateTime;

public class Event {
    private String title;
    private ZonedDateTime start;
    private int durationMinutes;
    private String zone;
    private String track;

    public Event(String title, ZonedDateTime start, int durationMinutes, String zone, String track) {
        this.title = title;
        this.start = start;
        this.durationMinutes = durationMinutes;
        this.zone = zone;
        this.track = track;
    }
    public  String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public ZonedDateTime getStart() {
        return start;
    }
    public void setStart(ZonedDateTime start) {
        this.start = start;
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    public String getZone() {
        return zone;
    }
    public void setZone(String zone) {
        this.zone = zone;
    }
    public String getTrack() {
        return track;
    }
    public void setTrack(String track) {
        this.track = track;
    }

    public String label() {
        return String.format(title +", " + "track:" + track);
    }
    public ZonedDateTime end() {
        return start.plusMinutes(durationMinutes);
    }
    @Override
    public String toString() {
       return String.format(" \n" + "Start:" + start + " \n" +" End:  " + end()+ " \n"+ " Zone:   "+ zone+" " +  " \n"+ " " + label());
    }
}
