import java.util.Arrays;
import java.util.Collections;
public class inbuilt {
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void printArray(Integer arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5, 4, 1,3,2};
        Integer arr2[] = {5, 4, 1, 3, 2};
        // Arrays.sort(arr);
        // Arrays.sort(arr, 0, 3);
        //printArr(arr);

        // Decreasing order
        Arrays.sort(arr2, Collections.reverseOrder());
        printArray(arr2);
    }
}
