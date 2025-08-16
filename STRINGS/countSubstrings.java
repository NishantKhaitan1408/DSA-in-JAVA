public class countSubstrings{
    public static int countSubstrings(String str){
        int res = 0;
        for(int i = 0; i<str.length(); i++){
            for(int j=i; j<str.length(); j++){
                if(str.charAt(i) == str.charAt(j)){
                    res ++;
                }
            }
        }
        return res++;
    }
    public static void main(String[] args) {
         String str = "abcab";
         System.out.println(countSubstrings(str));
    }
}