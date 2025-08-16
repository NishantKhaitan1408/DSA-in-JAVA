public class stringLength {
    public static int stringLength(String str){
        if(str.length() == 0){
            return 0;
        }
        return stringLength(str.substring(1)) + 1;
        //substring creates a new string each time
    }
    public static void main(String[] args) {
        System.out.println(stringLength("hello"));
    }
}
