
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

        // Checks whether the lab coat is green.
        if (labCoatColour.equalsIgnoreCase("Green")) {
            scientistType = "Biologist";

        // Checks whether the lab coat is purple.
        } else if (labCoatColour.equalsIgnoreCase("Purple")) {
            scientistType = "Physicist";

        // Checks whether the lab coat is white.
        } else if (labCoatColour.equalsIgnoreCase("White")) {
            scientistType = "Pharmacist";

        // Checks whether the lab coat is blue.
        } else if (labCoatColour.equalsIgnoreCase("Blue")) {
            scientistType = "Climatologist";

        // Checks whether the lab coat is yellow.
        } else if (labCoatColour.equalsIgnoreCase("Yellow")) {
            scientistType = "Geneticist";

        // Checks whether the lab coat is red.
        } else if (labCoatColour.equalsIgnoreCase("Red")) {
            scientistType = "Zoologist";

        // Assigns an unknown type if the colour is not recognised.
        } else {
            scientistType = "Unknown scientist";
        }
    }

    // Prints a description containing the scientist's details.
    public void printScientistDetails() {

        // Determines the scientist's profession before displaying details.
        determineScientistType();

        // Displays the scientist's information.
        System.out.println("SCIENTIST DETAILS");
        System.out.println("Height: " + height);
        System.out.println("Hair colour: " + hairColour);
        System.out.println("18 or older: " + isAdult);
        System.out.println("Lab coat colour: " + labCoatColour);
        System.out.println("Scientist type: " + scientistType);
    }
}
