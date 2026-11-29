import java.io.IOException;

import java.io.File;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

// Translates the text file into club objects using BufferedReader and PrintWriter as was taught in CS180
public class ClubStorage {
    private static final String HEADER = "name,category,day,start,end,location";
    private final File file;

    public ClubStorage(String filename) {
        // Saving the file's address so that other methods can access the same file
        // Using the Java File API here so that we can later check if the file exists with file.exists()
        this.file = new File(filename);
    }

    public ArrayList<Club> load() {
        // Using an ArrayList so that the length can be adjusted depending on the user
        ArrayList<Club> clubs = new ArrayList<>();

        // Start with an empty list
        boolean fileFound = file.exists();
        if (!fileFound) {
            return clubs; 
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            // Need to skip the header line
            br.readLine();

            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                // Skipping lines of the improper format so that the program doesn't crash and 
                // the user can continue using the program
                if (parts.length != 6) {
                    System.out.println("Skipping bad line " + lineNumber + ": " + line);
                    continue;
                }
                // Using LocalTime so that the program can later sort chronologically and check
                // for overlapping time conflicts
                Club club = new Club(parts[0], parts[1], DayOfWeek.valueOf(parts[2]),
                        LocalTime.parse(parts[3]), LocalTime.parse(parts[4]), parts[5]);
                clubs.add(club);
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
        return clubs;
    }

    // Rewrites the entire file so that the file will always match the list
    // Is simpler and quicker as user will not likely have more than a handful of clubs in the file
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