package recursion_java;
import java.util.Scanner;

public class SumOfDigit {

    public static int sumDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return (num % 10) + sumDigits(num / 10);
    }

    public static void main(String[] args) {
        Scanner sd = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sd.nextInt();
        int result = sumDigits(num);
        System.out.println("Sum of digits: " + result);
        sd.close();
    }
}
