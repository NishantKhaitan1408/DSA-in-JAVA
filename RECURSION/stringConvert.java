public class stringConvert {
    static String digits[] = {"zero", "one", "two", "three", "four", "five", "six", "seven",
    "eight", "nine"};
    public static void stringConvert(int n){
        if(n == 0){
            return ;
        }
        int lastDigit = n % 10;
        stringConvert(n/10);
        System.out.print(digits[lastDigit] + " ");
    }
    public static void main(String[] args) {
        stringConvert(2019);
        System.out.println();
    }
}
