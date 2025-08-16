public class stringMergeSort {
    public static String[] stringMergeSort(String arr[], int si, int ei){
        //base case
        if(si == ei){
            String A[] = { arr[si] };
            return A;
        }
        //divide
        int mid = si + (ei - si) / 2;
        String arr1[] = stringMergeSort(arr, si, mid);
        String arr2[] = stringMergeSort(arr, mid+1, ei);
        String arr3[] = merge(arr1, arr2);
        return arr3;
    }
    public static String[] merge(String arr1[], String arr2[]){
        int m = arr1.length;
        int n = arr2.length;
        int i = 0, j = 0, k = 0;
        String arr3[] = new String[m+n];
        while(i<m && j<n){
            if(isAlphabeticallySmaller(arr1[i], arr2[j])){
                arr3[k] = arr1[i];
                k++;
                i++;
            } else {
                arr3[k] = arr2[j];
                k++;
                j++;
            }
        }
        while(i < m){
            arr3[k++] = arr1[i++];
        }
        while(j < n){
            arr3[k++] = arr2[j++];
        }
        return arr3;
    }
    public static boolean isAlphabeticallySmaller(String str1, String str2){
        if(str1.compareTo(str2) < 0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String arr[] = {"sun", "earth", "mars", "mercury"};
        String arr1[] = stringMergeSort(arr, 0, arr.length-1);
        for(int i=0; i<arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }
        System.out.println();
    }
}