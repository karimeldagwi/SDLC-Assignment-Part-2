
import java.util.ArrayList;
import java.util.Scanner;

import helpers.PatronFileHelper;
import models.Patron;
import repository.PatronRepository;

/*
    Name: Karim Eldagwi
    Classname: CEN-3024C
    Date: Feb 9th, 2026

    LMS: This is the Main menu class.
    Contains a switch case to get user's
    input and perform the respective
    operation.
*/
public class LMS {

    // Storage file path
    private static final String FILE_PATH = "src/database/patrons.txt";

    public static void main(String[] args) {
        // 1) Read data and store the data from the above path
        ArrayList<Patron> patrons = PatronFileHelper.loadPatrons(FILE_PATH);

        // 2) Initialize Repository
        PatronRepository repository = new PatronRepository(patrons);

        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Choose an option: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    repository.addPatron(input);
                    // Rewrite the entire file based on changes
                    PatronFileHelper.savePatrons(FILE_PATH, patrons);
                    break;
                case "2":
                    repository.removePatron(input);
                    // Rewrite the entire file based on changes
                    PatronFileHelper.savePatrons(FILE_PATH, patrons);
                    break;
                case "3":
                    repository.displayPatrons();
                    break;
                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1-4.");
            }
            System.out.println();
        }

        input.close();
    }

    /*
        Name: displayMenu()
        Arguments: None
        Explanation: Allows the user to view the main menu
    */
    private static void displayMenu() {
        System.out.println("==== LMS Menu ====");
        System.out.println("1) Add patron");
        System.out.println("2) Remove patron");
        System.out.println("3) Print all patrons");
        System.out.println("4) Exit");
        System.out.println("==================");
    }
}
