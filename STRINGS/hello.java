// public class hello {
//     public static String toUppercase(String str){
//         StringBuilder sb = new StringBuilder("");
//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);
//         for(int i=1; i<str.length(); i++){
//             if(str.charAt(i)==' ' && i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));
//             } else {
//                 sb.append(str.charAt(i));
//             }
//         }
//         return sb.toString();
//     }
//     public static String compress(String str){
//         String newStr = "";
//         for(int i=0; i<str.length(); i++){
//             Integer count = 1;
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             newStr += str.charAt(i);
//             if(count > 1){
//                 newStr += count.toString();
//             }
//         }
//         return newStr;
//     }
//     public static void main(String[] args) {
//         String str = "aaabbcccdd";
//         System.out.println(compress(str));
//     }
// }


import java.util.Arrays;

public class hello {
    public static void Anagram(String str1, String str2){
        str1.toLowerCase();
        str2.toLowerCase();
        if(str1.length() == str2.length()){
            char[] str1charArray = str1.toCharArray();
            char[] str2charArray = str2.toCharArray();
            Arrays.sort(str1charArray);
            Arrays.sort(str2charArray);
            boolean result = Arrays.equals(str1charArray, str2charArray);
            if(result){
                System.out.println("Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        } else {
            System.out.println("Not Anagram");
        }
    }
    public static void main(String[] args) {
        String str1 = "done";
        String str2 = "node";
        Anagram(str1, str2);
    }
}