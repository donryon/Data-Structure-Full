package dinesh;
import java.util.Scanner;
public class digitsum{
    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n != 0) {
            // Extract the last digit
            int last = n % 10;
            // Add last digit to sum
            sum += last;
            // Remove the last digit
            n /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
    	Scanner sd=new Scanner(System.in);
        int n = sd.nextInt();
        System.out.println(sumOfDigits(n));
    }
}