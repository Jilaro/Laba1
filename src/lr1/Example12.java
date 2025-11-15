package lr1;

import java.util.Scanner;
import  java.time.LocalDate;

public class Example12 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Сколько вам лет: ");
    int birthYear = in.nextInt();

    int currentYear = LocalDate.now().getYear();
    int age = currentYear - birthYear;

    System.out.printf("Вы %d года рождения", age);
    in.close();

    }
}
