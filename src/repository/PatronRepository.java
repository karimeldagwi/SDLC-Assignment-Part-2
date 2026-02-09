package repository;
import java.util.ArrayList;
import java.util.Scanner;

import helpers.Helper;
import models.Patron;

/*
    Name: Karim Eldagwi
    Classname: CEN-3024C
    Date: Feb 9th, 2026
    Repository contains all the CRUD Operations
    1. Add a Patron
    2. Remove a Patron
    3. Display Patrons
*/
public class PatronRepository {

    private ArrayList<Patron> patrons;

    public PatronRepository(ArrayList<Patron> patrons) {
        this.patrons = patrons;
    }

    public void addPatron(Scanner input) {
        System.out.print("Enter 7-digit ID: ");
        Integer id = Helper.tryParseInt(input.nextLine().trim());

        if (id == null || !Helper.isSevenDigitId(id)) {
            System.out.println("ERROR: ID must be a 7-digit number.");
            return;
        }

        if (findPatronById(id) != null) {
            System.out.println("ERROR: That ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter address: ");
        String address = input.nextLine().trim();

        System.out.print("Enter fine (0 to 250): ");
        Double fine = Helper.tryParseDouble(input.nextLine().trim());

        if (fine == null || fine < 0 || fine > 250) {
            System.out.println("ERROR: Fine must be between 0 and 250.");
            return;
        }

        patrons.add(new Patron(id, name, address, fine));
        System.out.println("Patron added.");
        displayPatrons();
    }

    public void removePatron(Scanner input) {
        System.out.print("Enter ID to remove: ");
        Integer id = Helper.tryParseInt(input.nextLine().trim());

        if (id == null) {
            System.out.println("ERROR: ID must be numeric.");
            return;
        }

        Patron p = findPatronById(id);
        if (p == null) {
            System.out.println("ERROR: Patron not found.");
            return;
        }

        this.patrons.remove(p);
        System.out.println("Patron removed.");
        displayPatrons();
    }

    public void displayPatrons() {
        if (patrons.isEmpty()) {
            System.out.println("(No patrons found.)");
            return;
        }
        for (Patron p : patrons) {
            System.out.println(p);
        }
    }

    private Patron findPatronById(int id) {
        for (Patron p : this.patrons) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

}
