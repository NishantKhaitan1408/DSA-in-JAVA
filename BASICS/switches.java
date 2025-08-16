
import java.util.*;
// public class switches {
//     public static void main(String[] args) {
//         int number = 10;
//         switch(number){
//             case 1 : System.out.println("samosa");
//             break;
//             case 2 : System.out.println("burger");
//             break;
//             case 3 : System.out.println("Mango shake");
//             break;
//             default : System.out.println("We realize we are dreaming");
//         }
//     }
// }

//Calculator

public class switches {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a:");
        int a = sc.nextInt();
        System.out.println("Enter b:");
        int b = sc.nextInt();
        System.out.println("Enter operator:");
        char operator = sc.next().charAt(0);

        switch(operator) {
            case '+' : System.out.println(a+b);
            break;
            case '-' : System.out.println(a-b);
            break;
            case '*' : System.out.println(a*b);
            break;
            case '/' : System.out.println(a/b);
            break;
            case '%' : System.out.println(a%b);
            break;
            default : System.out.println("wrong operator");
        }
    }
}
