import java.time.DayOfWeek;
import java.time.LocalTime;

// Using LocalTime to check for chronology and time conflicts
public class Club {
    private String name;
    private String category;
    private String location;
    private DayOfWeek day;
    private LocalTime start;
    private LocalTime end;

    public Club(String name, String category, DayOfWeek day,
                LocalTime start, LocalTime end, String location) {
        this.name = name;
        this.category = category;
        this.day = day;
        this.start = start;
        this.end = end;
        this.location = location;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
    public String getLocation() { return location; }

    // Two clubs count as overlapping when they are on the same day and one meet begins
    // before the other has ended.
    // Checks against another club, this gets looped over in main with warnConflicts for every club
    // so that most of the work remains inside main
    public boolean overlaps(Club other) {
        return day == other.getDay() && start.isBefore(other.getEnd()) && other.getStart().isBefore(end);
    }

    // toString() method to control how each club object is printed. Makes it readable
    @Override
    public String toString() {
        return name + " (" + category + ") - " + day + " " + start + "-" + end + " @ " + location;
    }
}