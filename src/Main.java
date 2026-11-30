import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    // Using BufferedReader to read the user's input to the program
    private static final BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        // Load the file right when the program begins and only then so that the file
        // only gets overwritten with changes
        ClubStorage storage = new ClubStorage("clubs.csv");
        ArrayList<Club> clubs = storage.load();

        // Using a loop so that the menu remains for use by the user until they choose to finish
        // with the exist button (6)
        while (true) {
            System.out.println("\nBoilerClubs");
            System.out.println("1) List clubs    2) Add club    3) Search by category    4) Delete a club    5) Weekly schedule    6) Quit");
            String choice = prompt("-- ");

            // Strings instead of numbers allow for other inputs (letters or chars) to not crash
            if (choice.equals("1")) {
                listClubs(clubs);
            } else if (choice.equals("2")) {
                Club newClub = readClub();
            
                warnConflicts(newClub, clubs);
                clubs.add(newClub);

                // .save(...) rewrites the file and saves the changes here in case the program closes
                storage.save(clubs);
                System.out.println("Club added");
            } else if (choice.equals("3")) {
                searchByCategory(clubs);
            } else if (choice.equals("4")) {
                deleteClub(clubs);
                storage.save(clubs);
            } else if (choice.equals("5")) {
                printSchedule(clubs);
            } else if (choice.equals("6")) {
                System.out.println("Bye bye!");
                break;
            } else {
                System.out.println("Please enter a number (1 - 6)");
            }
        }
    }

    // Helper method to hold error handling in one place
    private static String prompt(String message) {
        System.out.print(message);
        try {
            String line = in.readLine();
            if (line == null) {
                System.out.println("\nInput closed. Bye bye!");
                System.exit(0);
            }
            // .trim() in case of the user entering trailing spaces
            return line.trim();
        } catch (IOException e) {
            System.out.println("Could not read the input: " + e.getMessage());
            System.exit(1);
            return "";
        }
    }

    // Option 1
    private static void listClubs(ArrayList<Club> clubs) {
        if (clubs.isEmpty()) {
            System.out.println("Empty.");
            return;
        }
        for (int i = 0; i < clubs.size(); i++) {
            // Numbers start at 1 to make more sense for the user
            System.out.println((i + 1) + ". " + clubs.get(i));
        }
    }

    // Option 2
    private static Club readClub() {
        String name = readText("Name: ");
        String category = readText("Category: ");
        DayOfWeek day = readDay();
        LocalTime start = readTime("Start time (HH:MM, 24-hour): ");
        LocalTime end = readTime("End time (HH:MM, 24-hour): ");

        // Prevents the overlapping time conflict check from breaking 
        while (!end.isAfter(start)) {
            System.out.println("End time must be after start time.");
            end = readTime("End time (HH:MM, 24-hour): ");
        }

        String location = readText("Location: ");

        return new Club(name, category, day, start, end, location);
    }

    // Option 3
    private static void searchByCategory(ArrayList<Club> clubs) {
        String category = prompt("Category: ");
        boolean found = false;

        for (Club club : clubs) {
            // Not case-sensitive for easier use by the user
            if (club.getCategory().equalsIgnoreCase(category)) {
                System.out.println("- " + club);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No club found in " + category);
        }
    }

    // Option 4
    private static void deleteClub(ArrayList<Club> clubs) {
        if (clubs.isEmpty()) {
            System.out.println("No clubs deleted.");
            return;
        }
        listClubs(clubs);
        String input = prompt("Enter a number to remove: ");

        try {
            int number = Integer.parseInt(input);
            // Prevents crashing for out-of-bound inputs
            if (number < 1 || number > clubs.size()) {
                System.out.println("Invalid number.");
                return;
            }
    
            Club removed = clubs.remove(number - 1);
            System.out.println("Deleted " + removed.getName());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
        }
    }

    // Option 5
    private static void printSchedule(ArrayList<Club> clubs) {
        if (clubs.isEmpty()) {
            System.out.println("No clubs to print.");
            return;
        }

        for (DayOfWeek day : DayOfWeek.values()) {
            ArrayList<Club> today = new ArrayList<>();

            for (Club club : clubs) {
                if (club.getDay() == day) {
                    // Chronological order for ease of organization for the user 
                    int position = 0;
                    while (position < today.size()
                            && today.get(position).getStart().isBefore(club.getStart())) {
                        position++;
                    }
                    today.add(position, club);
                }
            }
            // Skip days that don't have meetings so it only prints like a to-do list rather
            // than contain redundant information
            if (today.isEmpty()) {
                continue;
            }

            System.out.println(day + ":");
            for (Club club : today) {
                System.out.println("  " + club.getStart() + "-" + club.getEnd() + "  "
                        + club.getName() + " @ " + club.getLocation());
            }
        }
    }

    // Checks for time conflicts, but doesn't block the addition of a new club
    // The user might want to be in both and attend both meetings with their own discretion
    private static void warnConflicts(Club newClub, ArrayList<Club> clubs) {
        for (Club existing : clubs) {
            if (newClub.overlaps(existing)) {
                System.out.println("Warning: conflicts with " + existing.getName()
                        + " (" + existing.getDay() + " " + existing.getStart()
                        + "-" + existing.getEnd() + ")");
            }
        }
    }

    // Reads and checks if user input is valid for words (name, category, location)
    private static String readText(String message) {
        while (true) {
            String text = prompt(message);
            if (text.isEmpty() || text.contains(",")) {
                System.out.println("Can't be empty or contain commas.");
            } else {
                return text;
            }
        }
    }

    // Reads and checks if user input is valid for the day
    // Not case-sensitive for easier use
    private static DayOfWeek readDay() {
        while (true) {
            try {
                return DayOfWeek.valueOf(prompt("Day (ex. Monday): ").toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Not a valid day.");
            }
        }
    }

    // Reads and checks if user input is valid for the time
    // Using LocalTime.parse rather than having to create own checks
    private static LocalTime readTime(String message) {
        while (true) {
            try {
                return LocalTime.parse(prompt(message));
            } catch (DateTimeParseException e) {
                System.out.println("Please use HH:MM, like 18:30.");
            }
        }
    }
}