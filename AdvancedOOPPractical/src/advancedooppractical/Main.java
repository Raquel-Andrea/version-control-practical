
package advancedooppractical;

// Main class used to run and test the Advanced OOP program.
public class Main {

    // Main method where the program starts executing.
    public static void main(String[] args) {

        // Creates a Scientist object with a green lab coat.
        Scientist scientist1 = new Scientist(175, "Brown", true, "Green");

        // Calls the method to display the scientist's details.
        scientist1.printScientistDetails();

        // Prints an empty line to separate the two descriptions.
        System.out.println();

        // Creates a Doctor object with 10 years of experience.
        Doctor doctor1 = new Doctor(180, "Black", true, 10);

        // Calls the method to display the doctor's details.
        doctor1.printDoctorDetails();
    }
}
