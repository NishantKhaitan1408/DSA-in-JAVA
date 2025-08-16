
import java.util.*;
public class sumdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = sumDigits(n);
        System.out.println("Sum of digits = "+sum);
    }
    public static int sumDigits(int n){
        int sumofDigits = 0;
        while(n > 0) {
            int LastDigit = n % 10;
            sumofDigits = sumofDigits + LastDigit;
            n = n / 10;
        }
        return sumofDigits;
    }
}
