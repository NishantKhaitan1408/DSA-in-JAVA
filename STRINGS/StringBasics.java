import java.util.*;
public class StringBasics{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name:");
        String name = sc.nextLine();
        System.out.println(name);
        System.out.println(name.length());
    }
}