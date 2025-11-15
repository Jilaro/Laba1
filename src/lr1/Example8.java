package lr1;

import java.util.Scanner;

public class Example8 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Какой сегодня день недели? ");
    String days_of_week = in.nextLine();

    System.out.println("Какой сейчас месяц? ");
    String month = in.nextLine();

    System.out.println("Какое сейчас число? ");
    int month_number = in.nextInt();

    System.out.printf("День недели: %s Месяц: %s Число: %d \n", days_of_week, month, month_number);
    in.close();

    }
}
