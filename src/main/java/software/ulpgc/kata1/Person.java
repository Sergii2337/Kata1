package software.ulpgc.kata1;

import java.time.LocalDate;

public record Person(String name, LocalDate birthDate){

    public int age() {
        LocalDate today = LocalDate.now();
        int age = today.getYear() - birthDate.getYear();
        if (birthDate.plusYears(age).isAfter(today)) {
            age--;
        }
        return age;
    }
}