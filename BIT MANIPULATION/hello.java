public class hello {
    public static void evenOdd(int n){
        /*
         AGAR LSB 0 HUA TOH EVEN
         AGAR LSB 1 HUA TOH ODD
         */
        int bitMask = 1;
        if((n & bitMask) == 0){
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
    public static int getIthBit(int n, int i){
        int bitMask = 1 << i;
        if((n & bitMask) == 0){
            return 0;
        } else{
            return 1;
        }
    }
    public static int setIthBit(int n, int i){
        int bitMask = 1 << i;
        return n | bitMask;
    }
    public static int clearIthBit(int n, int i){
        int bitMask = ~(1 << i);
        return n & bitMask;
    }
    public static int updateIthBit(int n, int i, int newBit){
        if(newBit == 0){
            return clearIthBit(n, i);
        } else {
            return setIthBit(n, i);
        }
    }
    public static int clearIthBits(int n, int i){
        int bitMask = -1 << i;
        return n & bitMask;
    }
    public static boolean isPowerOfTwo(int n){
        if( (n & (n-1)) == 0){
            return true;
        } else {
            return false;
        }
    }
    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){
                count++;
            }
            n = n >> 1;
        }
        return count;
    }
    public static int fastExpo(int a, int n){
        int ans = 1;
        while (n > 0) {
            if((n & 1) != 0){
                ans = ans * a;
            }
            a = a*a;
            n = n >> 1;    
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(getIthBit(15, 5));
        System.out.println(setIthBit(10, 2));
        System.out.println(clearIthBit(10, 1));
    }
}
