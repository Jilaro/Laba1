package lr1;
import java.util.Scanner;

public class Example15 {

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        int FirstNum = in.nextInt();

        System.out.println("Введите второе число: ");
        int SecondNum = in.nextInt();

        int sumNum = FirstNum + SecondNum;
        int difference = FirstNum - SecondNum;

        System.out.printf("Сумма введённых чисел: %d Разница введённых чисел: %d", sumNum, difference);

    }
}
