package lr1;

import java.util.Scanner;

public class Example9 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Введите название месяца? ");
    String name_month = in.nextLine();

    System.out.println("Сколько в нём дней? ");
    int count_days = in.nextInt();

    System.out.printf("Указанный месяц: %s В нём: %d дней \n", name_month, count_days);
    in.close();

    }
}
