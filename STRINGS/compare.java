public class compare {
    public static void main(String[] args) {
        String s1 = "Tony";
        String s2 = "Tony";
        // s2 points to s1 only
        String s3 = new String("Tony"); //new string is created 
        if(s1 == s2){  // == check from the object level
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        if(s1 == s3){
            System.out.println("Strings are equal");
        } else{
            System.out.println("Strings are not equal");
        }
        if(s1.equals(s3)){
            System.out.println("Strings are equal");
        } else{
            System.out.println("Strings are not equal");
        }
    }
}
