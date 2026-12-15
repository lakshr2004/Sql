class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1 ;

        while(left < right){
            int mid = (left + right) / 2;

            if(nums[mid] > nums[right]){
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        int min = left;

        int low = 0;
        int high = min - 1;

        while(low <= high){
            int mid1 = (low + high) / 2;

            if(nums[mid1] == target){
                return mid1;
            }else if(nums[mid1] > target){
                high = mid1 - 1;
            }else{
                low = mid1 + 1;
            }
        }

        int low1 = min;
        int high1 = nums.length - 1;

        while(low1 <= high1){
            int mid2 = (low1 + high1) / 2;

            if(nums[mid2] == target){
                return mid2;
            }else if(nums[mid2] > target){
                high1 = mid2 - 1;
            }else{
                low1 = mid2 + 1;
            }
        }
        return - 1;
    }
}