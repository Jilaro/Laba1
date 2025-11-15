package timus.task1293;
import java.util.Scanner;


public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        long n = in.nextLong();
        long a = in.nextLong();
        long b = in.nextLong();

        System.out.println(2L * n * a * b);
    }
}