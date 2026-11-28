import java.time.DayOfWeek;
import java.time.LocalTime;

// One club and its weekly meeting. LocalTime makes overlap checks easy later.
public class Club {
    private String name;
    private String category;
    private String location;
    private DayOfWeek day;
    private LocalTime start;
    private LocalTime end;
    private boolean joined;

    public Club(String name, String category, DayOfWeek day,
                LocalTime start, LocalTime end, String location) {
        this.name = name;
        this.category = category;
        this.day = day;
        this.start = start;
        this.end = end;
        this.location = location;
        this.joined = false;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
    public String getLocation() { return location; }
    public boolean isJoined() { return joined; }
    public void setJoined(boolean joined) { this.joined = joined; }

    @Override
    public String toString() {
        return name + " (" + category + ") - " + day + " " + start + "-" + end + " @ " + location
                + (joined ? " [joined]" : "");
    }
}