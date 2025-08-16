
import java.util.*;;
// public class ifelse {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the age:");
//         int age = sc.nextInt();
//         if(age >= 18){
//             System.out.println("vote,drive");
//         }
//         else{
//             System.out.println("not adult");
//         }
//     }
// }

//Largest of 2 numbers

// public class ifelse{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.print("Enter first number:");
//         int num1 = sc.nextInt();
//         System.out.print("Enter second number:");
//         int num2 = sc.nextInt();
//         if(num1 > num2){
//             System.out.println(num1);
//         }
//         else{
//             System.out.println(num2);
//         }
//     }
// }

//Print number is even or odd

public class ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        if(num % 2 == 0){
            System.out.println("Even Number");
        }
        else{
            System.out.println("Odd Number");
        }
    }
}