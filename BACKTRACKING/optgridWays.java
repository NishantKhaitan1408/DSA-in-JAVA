public class optgridWays {
    public static int fact(int n){
        int fact = 1;
        if(n == 0){
            fact = 1;
        }
        for(int i=1; i<=n; i++){
            fact = fact * i;
        }
        return fact;
    }
    public static int optgridWays(int i, int j, int n, int m){
        //base case
        if(i==n-1 && j==m-1){
            return 1;
        } else if(i==n || j==m){
            return 0;
        }
        int ch = fact(n+m-2);
        int rep= fact(n-1)*fact(m-1);
        int totWays = ch/rep;
        return totWays;
    }
    public static void main(String[] args) {
        int n=4,m=4;
        System.out.println(optgridWays(0, 0, n, m));
    }
}
