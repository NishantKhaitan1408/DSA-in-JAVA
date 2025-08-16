class Solution {
    public static int maximum69Number(int num) {
        int divisor = 1000;
        int result = 0;
        while(divisor>0)
        {
            int digit = num/divisor;
            num = num%divisor;
            if(digit==6)
            {
                result = result*10+9;
                divisor = divisor/10;
                break;
            }
            else
            {
                result = result*10+digit;
                divisor = divisor/10;
            }
        }

        while(divisor>0)
        {
            result = result*10+(num/divisor);
            num = num%divisor;
            divisor = divisor/10;
        }
        return result;
    }
    public static void main(String[] args){
        int numb = 9669;
        System.out.println(maximum69Number(numb));
    }
}