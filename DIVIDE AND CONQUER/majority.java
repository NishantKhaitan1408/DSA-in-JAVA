//BRUTE FORCE --> O(n^2)
// public class majority{
//     public static int majorityElement(int nums[]){
//         int majorityCount = nums.length/2;
//         for(int i=0; i<nums.length; i++){
//             int count = 0;
//             for(int j=0; j<nums.length; j++){
//                 if(nums[i] == nums[j]){
//                     count++;
//                 }
//             }
//             if(count > majorityCount){
//                 return nums[i];
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int[] nums = {2, 2, 1, 1, 1, 2, 2};
//         System.out.println(majorityElement(nums));
//     }
// }

//DIVIDE AND CONQUER --> O(nlogn)
public class majority{
        public static int majorityElement(int nums[], int si, int ei){
            //base case
            if(si == ei){
                return nums[si];
            }
            //kaam- recurse the left and right halves of the slice
            int mid = si + (ei-si)/2;
            int left = majorityElement(nums, si, mid);
            int right = majorityElement(nums, mid+1, ei);

            //if the two halves have the same element as majority element, return it
            if(left == right){
                return left;
            }

            //otherwise count each element and return the winner
            int leftCount = countInRange(nums, left, si, ei);
            int rightCount = countInRange(nums, right, si, ei);

            return leftCount > rightCount ? left : right;
        }
        public static int countInRange(int nums[], int num, int si, int ei){
            int count = 0;
            for(int i=si;i<=ei; i++){
                if(nums[i] == num){
                    count ++;
                }
            }
            return count;
        }
    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2, 2};
        
    }
}