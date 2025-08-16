
/*
      *
     **
    ***
   ****   
 */
public class pattern6 {
    public static void inverted_rotated_half_Pyramid(int totRows){
        for(int i=1; i<=totRows; i++){
            //spaces
            for(int j=1; j<=totRows-i; j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        inverted_rotated_half_Pyramid(4);
    }
}
