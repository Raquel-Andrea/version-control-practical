
package advancedooppractical;

// The Doctor class inherits common attributes from the Person class.
public class Doctor extends Person {

    // Stores the doctor's professional ranking.
    String ranking;

    // Stores the number of years the doctor has worked.
    int yearsExperience;

    // Constructor used to initialise the Person and Doctor attributes.
    public Doctor(int height, String hairColour,
                  boolean isAdult, int yearsExperience) {

        // Calls the parent class constructor to initialise Person attributes.
        super(height, hairColour, isAdult);

        // Assigns the years of experience to the doctor object.
        this.yearsExperience = yearsExperience;
    }

    // Determines the doctor's ranking based on years of experience.
    public void determineRanking() {

        // Doctors with 0 to 6 years of experience are medical students.
        if (yearsExperience >= 0 && yearsExperience <= 6) {
            ranking = "Medical student";

        // Doctors with 7 to 8 years of experience are interns.
        } else if (yearsExperience >= 7 && yearsExperience <= 8) {
            ranking = "Intern";

        // Doctors with 9 to 16 years of experience are residents.
        } else if (yearsExperience >= 9 && yearsExperience <= 16) {
            ranking = "Resident";

        // Doctors with 17 to 20 years of experience are fellows.
        } else if (yearsExperience >= 17 && yearsExperience <= 20) {
            ranking = "Fellow";

        // Doctors with 21 or more years of experience are attending doctors.
        } else if (yearsExperience >= 21) {
            ranking = "Attending";

        // Handles invalid negative years of experience.
        } else {
            ranking = "Invalid experience";
        }
    }

    // Prints a description containing the doctor's personal and professional details.
    public void printDoctorDetails() {

        // Determines the doctor's ranking before displaying the details.
        determineRanking();

        // Displays the doctor's information.
        System.out.println("DOCTOR DETAILS");
        System.out.println("Height: " + height);
        System.out.println("Hair colour: " + hairColour);
        System.out.println("18 or older: " + isAdult);
        System.out.println("Years of experience: " + yearsExperience);
        System.out.println("Doctor ranking: " + ranking);
    }
}
