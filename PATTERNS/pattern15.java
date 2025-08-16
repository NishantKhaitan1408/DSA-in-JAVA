
/*
        1
      2 1 2
    3 2 1 2 3
  4 3 2 1 2 3 4
5 4 3 2 1 2 3 4 5    
 */
public class pattern15 {
    
    public static void palindromic(int n){
        for(int i=0; i<=n; i++){
            //spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            //numbers-->descending
            for(int j=i; j>=1; j--){
                System.out.print(j);
            }
            //numbers-->ascending
            for(int j=2; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        palindromic(5);
    }
}
