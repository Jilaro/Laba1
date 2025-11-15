package lr1;
import java.util.Scanner;

public class Example14 {

    static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Введите число");
    int n = in.nextInt();

    int first = n-1;
    int second = n;
    int third  = n + 1;

    long sum = (long) first + second + third;
    long fourth = sum * sum; // квадрат суммы первых трёх

    System.out.printf("Последовательность: %d %d %d %d%n", first, second, third, fourth);

    }
}
