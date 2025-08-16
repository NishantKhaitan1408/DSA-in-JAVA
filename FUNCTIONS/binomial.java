
import java.util.*;
public class binomial {
    public static int factorial(int n){
        int f = 1;
        for(int i=1; i<=n; i++){
            f = f * i;
        }
        return f;
    }
    public static void binCoeff(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n-r);
        if(n >= r){
            int nCr = (fact_n)/(fact_r)*(fact_nmr);
            System.out.println(nCr);
        }else{
            System.out.println("Wrong input");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        binCoeff(n, r);
    }
}
