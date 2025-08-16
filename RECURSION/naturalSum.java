public class naturalSum {
    public static int naturalSum(int n) {
        if (n == 1) {
            return 1;
        }
        int snm1 = naturalSum(n-1);
        int sn = n + snm1;
        return sn;
    }
    public static void main(String[] args) {
        System.out.println(naturalSum(5));
    }
}
