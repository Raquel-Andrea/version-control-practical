package advancedooppractical;

// Scientist inherits attributes and methods from the Person class.
public class Scientist extends Person {

    // Additional attributes specific to a scientist.
    String labCoatColour;
    String scientistType;

    // Constructor used to initialise the Person and Scientist attributes.
    public Scientist(int height, String hairColour,
                     boolean isAdult, String labCoatColour) {

        // Calls the constructor of the parent class (Person).
        super(height, hairColour, isAdult);

        // Assigns the lab coat colour to the scientist object.
        this.labCoatColour = labCoatColour;
    }

    // Determines the type of scientist based on their lab coat colour.
    public void determineScientistType() {

        // Checks the lab coat colour to determine the scientist's profession.
        if (labCoatColour.equalsIgnoreCase("Green")) {
            scientistType = "Biologist";
        } else if (labCoatColour.equalsIgnoreCase("Purple")) {
            scientistType = "Physicist";
        } else if (labCoatColour.equalsIgnoreCase("White")) {
            scientistType = "Pharmacist";
        } else if (labCoatColour.equalsIgnoreCase("Blue")) {
            scientistType = "Climatologist";
        } else if (labCoatColour.equalsIgnoreCase("Yellow")) {
            scientistType = "Geneticist";
        } else if (labCoatColour.equalsIgnoreCase("Red")) {
            scientistType = "Zoologist";
        } else {
            // Assigns an unknown type if the colour is not recognised.
            scientistType = "Unknown scientist";
        }
    }

    // Overrides the built-in toString() method to return scientist details.
    @Override
    public String toString() {

        // Determines the scientist's profession before returning details.
        determineScientistType();

        // Returns a formatted description of the scientist object.
        return "SCIENTIST DETAILS\n"
                + "Height: " + height + "\n"
                + "Hair colour: " + hairColour + "\n"
                + "18 or older: " + isAdult + "\n"
                + "Lab coat colour: " + labCoatColour + "\n"
                + "Scientist type: " + scientistType;
    }

    // Prints the scientist details using the overridden toString() method.
    public void printScientistDetails() {
        System.out.println(toString());
    }
}
