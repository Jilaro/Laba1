package lr1;

import java.util.Scanner;
import java.time.LocalDate;

public class Example11 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Введите имя: ");
    String name = in.nextLine();

    System.out.println("Введите год рождения: ");
    int birthYear = in.nextInt();

    int currentYear = LocalDate.now().getYear();
    int age = currentYear - birthYear;

    System.out.printf("Имя: %s  %d года%n", name, age);
    in.close();

    }
}
