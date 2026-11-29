import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// The first menu that is shown to the user via the terminal for BoilerClubs
public class Main {
    private static final BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        // creates a ClubStorage object which writes and updates to the text file
        ClubStorage storage = new ClubStorage("clubs.csv");
        ArrayList<Club> clubs = storage.load();

        // loop for the user inputs, only ends when 3 is entered
        while (true) {
            System.out.println("\nBoilerClubs");
            System.out.println("1) List clubs    2) Add club    3) Search by category    4) Delete a club    5) Weekly schedule    6) Quit");
            String choice = prompt("-- ");

            // handles the user inputs
            if (choice.equals("1")) {
                listClubs(clubs);
            } else if (choice.equals("2")) {
                clubs.add(readClub());
                storage.save(clubs);
                System.out.println("Club added");
            } else if (choice.equals("3")) {
                searchByCategory(clubs);
            } else if (choice.equals("4")) {
                deleteClub(clubs);
                storage.save(clubs);
            } else if (choice.equals("6")) {
                System.out.println("Bye bye!");
                break;
            } else {
                System.out.println("Please enter a number (1 - 6)");
            }
        }
    }

    // helper method
    // handles errors in one place and
    private static String prompt(String message) {
        System.out.print(message);
        try {
            String line = in.readLine();
            if (line == null) {
                System.out.println("\nInput closed. Bye bye!");
                System.exit(0);
            }
            return line.trim();
        } catch (IOException e) {
            System.out.println("Could not read the input: " + e.getMessage());
            System.exit(1);
            return "";
        }
    }

    // option 1
    private static void listClubs(ArrayList<Club> clubs) {
        if (clubs.isEmpty()) {
            System.out.println("Empty.");
            return;
        }
        for (int i = 0; i < clubs.size(); i++) {
            System.out.println((i + 1) + ". " + clubs.get(i));
        }
    }

    // option 3
    private static void searchByCategory(ArrayList<Club> clubs) {
        String category = prompt("Category: ");
        boolean found = false;

        for (Club club : clubs) {
            if (club.getCategory().equalsIgnoreCase(category)) {
                System.out.println("- " + club);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No club found in " + category);
        }
    }

    //option 4
    private static void deleteClub(ArrayList<Club> clubs) {
        if (clubs.isEmpty()) {
            System.out.println("No clubs deleted.");
            return;
        }
        listClubs(clubs);
        String input = prompt("Enter a number to remove: ");

        try {
            int number = Integer.parseInt(input);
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

    // option 2; builds a new club from the users inputted information
    private static Club readClub() {
        String name = readText("Name: ");
        String category = readText("Category: ");
        DayOfWeek day = readDay();
        LocalTime start = readTime("Start time (HH:MM, 24-hour): ");
        LocalTime end = readTime("End time (HH:MM, 24-hour): ");

        while (!end.isAfter(start)) {
            System.out.println("End time must be after start time.");
            end = readTime("End time (HH:MM, 24-hour): ");
        }

        String location = readText("Location: ");

        return new Club(name, category, day, start, end, location);
    }

    // reads and checks if user input is valid for words (name, category, location)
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

    // reads and checks if user input is valid for the day
    private static DayOfWeek readDay() {
        while (true) {
            try {
                return DayOfWeek.valueOf(prompt("Day (ex. Monday): ").toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Not a valid day.");
            }
        }
    }

    // reads and checks if user input is valid for the time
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