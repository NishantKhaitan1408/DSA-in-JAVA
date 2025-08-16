public class sortedRotated {
    public static int sortedRotatedSearch(int arr[], int tar, int si, int ei){
        if(si > ei){
            return -1;
        }
        //kaam
        int mid = si + (ei - si)/2; //(si + ei)/2

        //case if taret element is at mid index
        if(arr[mid] == tar){
            return mid;
        }
        //mid on L1
        if(arr[si] <= arr[mid]){
            //case a: left
            if(arr[si] <= tar && tar <= arr[mid]){
               return sortedRotatedSearch(arr, tar, si, mid-1);
            } else {
                //case b: right
               return sortedRotatedSearch(arr, tar, mid+1, ei);
            }
        }
        //mid on L2
        else {
            //case c: right
            if(arr[mid] <= tar && tar <=arr[ei]){
                return sortedRotatedSearch(arr, tar, mid+1, ei);
            } else {
                //case d: left
                return sortedRotatedSearch(arr, tar, si, mid-1);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int tar = 0; //output - 4
        int tarIdx = sortedRotatedSearch(arr, tar, 0, arr.length-1);
        System.out.println(tarIdx);
    }
}
