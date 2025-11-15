package lr1;

import java.util.Scanner;

public class Example6 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("введите фамилию: ");
    String surname = in.nextLine();

    System.out.println("введите имя: ");
    String name = in.nextLine();

    System.out.println("введите отчество: ");
    String surname2 = in.nextLine();

    System.out.printf("Hello, %s %s %s \n", surname, name, surname2);
    in.close();
    }
}
