public class friendsPair {
    public static int friendsPair(int n){
        if(n == 1 || n == 2){
            return n;
        }
        //single
        int fnm1 = friendsPair(n-1);
        //paired
        int fnm2 = friendsPair(n-2);
        int pairWays = (n-1) * fnm2; 
        int totalWays = fnm1 + pairWays;
        return totalWays;
    }
    public static void main(String[] args) {
        System.out.println(friendsPair(4));
    }
}
