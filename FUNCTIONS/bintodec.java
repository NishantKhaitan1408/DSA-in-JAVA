
import java.util.*;
public class bintodec {
    public static void binToDec(int binNum){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;
        while(binNum > 0){
            int LastDigit = binNum % 10;
            decNum = decNum + (LastDigit * (int)Math.pow(2, pow)); //Type casting as the math.pow is in double 
            pow++;
            binNum = binNum / 10;  // for removing the last digit
        }
        System.out.println("decimal of "+myNum+" = "+decNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binNum;
        binNum = sc.nextInt();
        binToDec(binNum);
    }
}
