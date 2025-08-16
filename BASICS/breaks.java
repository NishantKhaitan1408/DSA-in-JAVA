
import java.util.*;

// public class breaks {
//     public static void main(String[] args) {
//         for(int i =1; i<=5; i++){
//             if(i == 3){
//                 break;
//             }
//             System.out.println(i);
//         }
//         System.out.println("I am out of the loop");
//     }
// }

public class breaks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter your number:");
            int number = sc.nextInt();
            if(number % 10 == 0){
                break;
            }
            System.out.println(number);
        } while(true);
        System.out.println("Wrong input");
    }
}
