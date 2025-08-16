
import java.util.*;
// public class ternary {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your marks:");
//         int marks = sc.nextInt();
//         String reportCard = (marks >= 33) ? "Pass" : "Fail";
//         System.out.println(reportCard);
//     }
// }
public class ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        String adult = (age >= 18) ? "Adult" : "Not Adult";
        System.out.println(adult);
    }
}

