package models;

/*
  Name: Karim Eldagwi
  Classname: CEN-3024C
  Date: Feb 9th, 2026
  Patron represents one library patron record.
  Stores: ID, name, address, and overdue fine.
*/
public class Patron {

    // -------------------------
    // Fields (instance variables)
    // -------------------------
    private int id; // seven-digit ID
    private String name;
    private String address;
    private double fine; // 0.00 to 250.00

    // -------------------------
    // Constructor
    // -------------------------
    public Patron(int id, String name, String address, double fine) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.fine = fine;
    }

    // -------------------------
    // Getters
    // -------------------------
    public int getId() {
        return id;
    }

    public double getFine() {
        return fine;
    }

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }

    // -------------------------
    // Setters
    // -------------------------

    public void setAddress(String address) {
        this.address = address;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    /*
        Name: toString()
        Arguments: None
        Explanation: for printing the object and String.format to display formatted output
    */
    @Override
    public String toString() {
        return String.format(
                "ID: %07d | Name: %-20s | Address: %-40s | Fine: %7.2f$",
                id, name, address, fine);
    }

}
