package software.ulpgc.kata1;

public class Person {

    private static final String DNI_LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

    private final String firstName;
    private final String lastName;
    private final String id;

    public Person(String firstName, String lastName, String id) {
        if (id == null || !id.matches("\\d{8}")) {
            throw new IllegalArgumentException("ID must contain exactly 8 digits: " + id);
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getId() {
        return id;
    }

    public String calculateDNI() {
        int index = Integer.parseInt(id) % DNI_LETTERS.length();
        return id + DNI_LETTERS.charAt(index);
    }
}