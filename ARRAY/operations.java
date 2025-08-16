

import java.util.*;

public class operations{
    public static void main(String[] args) {
        //creating an array
        int marks[] = new int[50];  //declaration  size[50]
        int numbers[] = {1,2,3};    //declaration + intialization size[3]  each memory-> 4 byte
        String fruits[] = {"apple", "mango", "orange"}; //each memory-> 1 Byte

        //input
        Scanner sc= new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        //Length of array
        System.out.println("length of array = "+ marks.length);

        //output
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);

        //update
        marks[2]=100;
        System.out.println(marks[2]);
    }
}