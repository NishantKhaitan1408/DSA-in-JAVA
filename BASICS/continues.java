
import java.util.*;
// public class continues {
//     public static void main(String[] args) {
//         for( int i =1; i<=5; i++){
//             if(i == 3){
//                 continue;
//             }
//             System.out.println(i);
//         }
//         System.out.println("3rd iteration is skipped");
//     }
// }

public class continues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter your number:");
            int n = sc.nextInt();
            if(n % 10 == 0){
                continue;
            }
            System.out.println(n);
        } while( true );
    }
}