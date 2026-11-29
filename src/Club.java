import java.time.DayOfWeek;
import java.time.LocalTime;

// Club object. Each new club saved/created by the user creates a new Club object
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

    // Time conflict check
    public boolean overlaps(Club other) {
        return day == other.getDay() && start.isBefore(other.getEnd()) && other.getStart().isBefore(end);
    }

    @Override
    public String toString() {
        return name + " (" + category + ") - " + day + " " + start + "-" + end + " @ " + location;
    }
}