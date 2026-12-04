package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        show(new Person("Pedro García", today.minusYears(30)));
        show(new Person("Ana López", today.minusYears(20).plusDays(1)));
        show(new Person("Luis Pérez", today.minusYears(20).minusDays(1)));
        show(new Person("Marta Ruiz", today));
        show(new Person("Hugo Ramos", today.minusYears(1)));
    }

    private static void show(Person person) {
        System.out.println(person.name() + " (" + person.birthDate() + "): " + person.age() + " años");
    }
}