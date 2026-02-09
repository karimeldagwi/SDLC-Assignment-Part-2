package helpers;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import models.Patron;

/*
    Name: Karim Eldagwi
    Classname: CEN-3024C
    Date: Feb 9th, 2026
    Helper methods to read/write patrons from/to a text file.
    File format (.txt separated by '-')
    id-name-address-fine
*/
public class PatronFileHelper {

    public static ArrayList<Patron> loadPatrons(String filePath) {
        ArrayList<Patron> loaded = new ArrayList<>();
        File file = new File(filePath);

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty())
                    continue;

                // Split into 4 parts based on the txt file pattern
                // Example: 1000042-Lily Phillips-65 Orchard Drive Buffalo NY-168.7
                String[] parts = line.split("-", 4);
                if (parts.length != 4) {
                    // skip bad line
                    continue;
                }

                Integer id = Helper.tryParseInt(parts[0].trim());
                String name = parts[1].trim();
                String address = parts[2].trim();
                Double fine = Helper.tryParseDouble(parts[3].trim());

                if (id == null || fine == null)
                    continue;

                loaded.add(new Patron(id, name, address, fine));
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Could not find file: " + filePath);
        }

        return loaded;
    }

    /*
     * Writes the current patron list back to the file in the same '-' format.
     * This supports your requirement of "storage file".
     */
    public static void savePatrons(String filePath, ArrayList<Patron> patrons) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            for (Patron p : patrons) {
                out.println(p.getId() + "-" + p.getName() + "-" + p.getAddress() + "-" + p.getFine());
            }
        } catch (IOException e) {
            System.out.println("ERROR: Could not write to file: " + filePath);
        }
    }
}