package software.ulpgc.kata1;

public class Main {

    static void main(String[] args) {
        System.out.println("=== Casos válidos ===");
        showPerson("Pedro", "García", "54782103");
        showPerson("Ana", "López", "01234567");   // empieza por cero
        showPerson("Luis", "Pérez", "00000000");  // todo ceros

        System.out.println("=== Casos inválidos ===");
        showPerson("Marta", "Ruiz", "123");         // demasiado corto
        showPerson("Juan", "Díaz", "123456789");    // demasiado largo
        showPerson("Eva", "Sanz", "12AB5678");      // contiene letras
        showPerson("Raúl", "Gil", "");              // vacío
        showPerson("Sara", "Vega", null);           // null
    }

    private static void showPerson(String firstName, String lastName, String id) {
        try {
            Person person = new Person(firstName, lastName, id);
            System.out.printf("%s %s → DNI %s%n",
                    person.getFirstName(), person.getLastName(), person.createDNI());
        } catch (IllegalArgumentException e) {
            System.out.printf("%s %s → ERROR: %s%n", firstName, lastName, e.getMessage());
        }
    }
}