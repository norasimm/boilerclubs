import java.io.IOException;

import java.io.File;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

// Reads and writes clubs as club objects in a CSV file
public class ClubStorage {
    private static final String HEADER = "name,category,day,start,end,location";
    private final File file;

    // Main.java creates this as the first thing it does
    public ClubStorage(String filename) {
        this.file = new File(filename);
    }

    // Reads the clubs csv text file and turns each line into a club object, adding it to the ArrayList
    public ArrayList<Club> load() {
        ArrayList<Club> clubs = new ArrayList<>();

        // Empty
        boolean fileFound = file.exists();
        if (!fileFound) {
            return clubs; 
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            // Reads the header line
            br.readLine();

            // Goes through each line of clubs.csv
            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                // Watches for lines that don't follow the proper format for club information
                if (parts.length != 6) {
                    System.out.println("Skipping bad line " + lineNumber + ": " + line);
                    continue;
                }
                // Creates new club object and adds to the ArrayList
                Club club = new Club(parts[0], parts[1], DayOfWeek.valueOf(parts[2]),
                        LocalTime.parse(parts[3]), LocalTime.parse(parts[4]), parts[5]);
                clubs.add(club);
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
        return clubs;
    }

    // Takes the ArrayList and updates the clubs.csv file
    public void save(ArrayList<Club> clubs) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println(HEADER);
            for (Club club : clubs) {
                pw.println(String.join(",", club.getName(), club.getCategory(), club.getDay().toString(),
                        club.getStart().toString(), club.getEnd().toString(), club.getLocation()));
            }
        } catch (IOException e) {
            System.out.println("Could not save " + file + ": " + e.getMessage());
        }
    }
}