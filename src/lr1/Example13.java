package lr1;
import java.util.Scanner;


public class Example13 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Введите первое число: ");
    int FirstNum = in.nextInt();

    System.out.println("Введите второе число: ");
    int SecondNum = in.nextInt();

    int sum = FirstNum + SecondNum;

    System.out.printf("Cумма чисел: %d%n ", sum);
    in.close();

    }
}
