
import java.util.*;
// public class elseif {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter yout income:");
//         int income = sc.nextInt();
//         int tax;
//         if(income < 500000){
//             tax = 0;
//         }
//         else if(income >= 500000 && income < 1000000){
//             tax = (int)(income * (0.2f)); 
//         }
//         else {
//             tax = (int)(income * (0.3f));
//         }
//         System.out.println("Your tax is "+tax);
//     }
// }

//Print the Largest of 3

public class elseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        if((A >= B) && (A>=C)){
            System.out.println("A is the Largest of 3");
        }
        else if(B >= C){
            System.out.println("B is the Largest of 3");
        }
        else {
            System.out.println("C is the Largest of 3");
        }
    }
}
