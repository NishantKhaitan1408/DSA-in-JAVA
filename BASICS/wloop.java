
import java.util.*;
// public class wloop {
//     public static void main(String[] args) {
//         int counter = 0;
//         while(counter < 3){
//             System.out.println("Hello World");
//             counter++;
//         }
//     }
// }

// Print the numbers from 1 to 10
// public class wloop {
//     public static void main(String[] args) {
//         int counter = 1;
//         while(counter <= 10){
//             System.out.println(counter);
//             counter++;
//         }
//     }
// }

// Print the numbers from 1 to n
// public class wloop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the range:");
//         int range = sc.nextInt();
//         int counter = 1;
//         while(counter <= range){
//             System.out.println(counter);
//             counter++;
//         }
//     }
// }

//Sum of first n Natural numbers

// public class wloop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the value of n:");
//         int n = sc.nextInt();
//         int sum=0;
//         int i = 1;
//         while(i <= n){
//             sum = sum + i;
//             i++;
//         }
//         System.out.println("Sum of first n Naturnal numbers is "+sum);
//     }
// }

//Reverse of a number

// public class wloop {
//     public static void main(String[] args){
//         int n = 140805;
//         while(n > 0){
//             int LastDigit = n % 10;
//             System.out.print(LastDigit);
//             n = n / 10;
//         }
//         System.out.println();
//     }
// }

//Reverse the given number

public class wloop {
    public static void main(String[] args) {
        int n = 140805;
        int rev=0;
        while( n > 0 ){
            int LastDigit = n % 10;
            rev = (rev * 10) + LastDigit;
            n = n / 10;
        }
        System.out.print(rev);
    }
}