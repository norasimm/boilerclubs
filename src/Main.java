// The first menu that is shown to the user via the terminal for BoilerClubs
public class Main {
    public static void main(String[] args) {
        System.out.println("BoilerClubs");
        System.out.println("1) List clubs    2) Add Club    3) Quit");
        //add smth to read input and handle the menu choices
        
        //temporary check for CCSV
        ClubStorage storage = new ClubStorage("clubs.csv");
        System.out.println(storage.load());
    }
}