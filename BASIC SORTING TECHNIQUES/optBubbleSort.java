// Time complexity for the given program is O(n) if the array is already sorted(Bubble Sort)

public class optBubbleSort {
    public static void optBubbleSort(int arr[]){
        int n = arr.length;
        for(int turn=0; turn<n-1; turn++){
            int swap = 0;
            for(int j=0; j<n-1-turn; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                }
            }
            if(swap == 0){
                break;
            }
        }
    }
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        optBubbleSort(arr);
        printArr(arr);
    }
}
