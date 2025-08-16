// public class hello{
//     public static int BinarySearch(int numbers[], int key){
//         int start = 0;
//         int end = numbers.length-1;
//         while(start <= end){
//             int mid = (start + end) / 2;
//             if(key == numbers[mid]){
//                 return mid;
//             }
//             else if(key > numbers[mid]){
//                 start = mid + 1;
//             } else {
//                 end = mid - 1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10, 12, 14};
//         System.out.println(BinarySearch(numbers, 10));
//     }
// }

// public class hello{
//     public static void Reverse(int numbers[]){
//         int first = 0;
//         int last = numbers.length - 1;
//         while(first < last){
//             int temp = numbers[last];
//             numbers[last] = numbers[first];
//             numbers[first] = temp;
//             first++;
//             last--;
//         }
//     }
//     public static void printArr(int numbers[]){
//         for(int i=0; i<numbers.length; i++){
//             System.out.print(numbers[i] + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10};
//         Reverse(numbers);
//         printArr(numbers);
//     }
// }

// public class hello{
//     public static void PairsArray(int numbers[]){
//         for(int i=0; i<numbers.length; i++){
//             int curr = numbers[i];
//             for(int j=i+1; j<numbers.length; j++){
//                 System.out.println("(" + curr + "," + numbers[j] + ")");
//             }
//             System.out.println();
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0; i<arr.length; i++){
//             System.out.println(arr[i] + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10};
//         PairsArray(numbers);
//     }
// }


