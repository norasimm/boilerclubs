import java.io.IOException;

import java.io.File;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

// reads and writes clubs as club objects in a CSV file
public class ClubStorage {
    private static final String HEADER = "name,category,day,start,end,location,joined";
    private final File file;

    public ClubStorage(String filename) {
        //turn the text file clubs.csv into a file
        this.file = new File(filename);
    }

    //reads the clubs csv text file and turns it into a club object, adding it to the ArrayList
    public ArrayList<Club> load() {
        ArrayList<Club> clubs = new ArrayList<>();
        boolean fileFound = file.exists();
        if (!fileFound) {
            return clubs; 
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            // reads the header line
            br.readLine();

            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                // watches for lines that don't follow the proper format for club information
                if (parts.length != 7) {
                    System.out.println("Skipping bad line " + lineNumber + ": " + line);
                    continue;
                }
                // creates new club object and adds to the ArrayList
                Club club = new Club(parts[0], parts[1], DayOfWeek.valueOf(parts[2]),
                        LocalTime.parse(parts[3]), LocalTime.parse(parts[4]), parts[5]);
                club.setJoined(Boolean.parseBoolean(parts[6]));
                clubs.add(club);
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
        return clubs;
    }

    //takes the ArrayList and updates the clubs.csv file
    public void save(ArrayList<Club> clubs) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println(HEADER);
            for (Club club : clubs) {
                pw.println(String.join(",", club.getName(), club.getCategory(), club.getDay().toString(),
                        club.getStart().toString(), club.getEnd().toString(), club.getLocation(),
                        String.valueOf(club.isJoined())));
            }
        } catch (IOException e) {
            System.out.println("Could not save " + file + ": " + e.getMessage());
        }
    }
}