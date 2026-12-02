package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        show("Pedro García", today.minusYears(30));
        show("Ana López", today.minusYears(20).plusDays(1));
        show("Luis Pérez", today.minusYears(20).minusDays(1));
        show("Marta Ruiz", today);
        show("Hugo Ramos", today.minusYears(1));
        show("Eva Sanz", today.plusDays(1));
        show("Raúl Gil", null);
    }

    private static void show(String name, LocalDate birthDate) {
        try {
            Person person = new Person(name, birthDate);
            System.out.println(person.name() + " (" + person.birthDate() + "): " + person.age() + " años");
        } catch (IllegalArgumentException e) {
            System.out.println(name + " (" + birthDate + "): error, " + e.getMessage());
        }
    }
}