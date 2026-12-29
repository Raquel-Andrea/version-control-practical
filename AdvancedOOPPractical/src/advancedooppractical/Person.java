
package advancedooppractical;

// The Person class is the parent class (superclass).
// Other classes, such as Scientist and Doctor, will inherit from it.
public class Person {

    // These variables store the common details of a person.
    int height;
    String hairColour;
    boolean isAdult;

    // Constructor used to initialise the attributes of a Person object.
    public Person(int height, String hairColour, boolean isAdult) {

        // Assigns the supplied height to the person's height variable.
        this.height = height;

        // Assigns the supplied hair colour to the person's hairColour variable.
        this.hairColour = hairColour;

        // Stores whether the person is 18 years old or older.
        this.isAdult = isAdult;
    }
}
