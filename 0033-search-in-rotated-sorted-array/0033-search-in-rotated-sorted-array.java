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

        int l = 0;
        int r = min - 1;

        while(l <= r){
            int mid1 = (l + r) / 2;
            if(nums[mid1] == target){
                return mid1;
            }else if(nums[mid1] < target){
                l = mid1 + 1;
            }else{
                r = mid1 - 1;
            }
        }

        int l1 = min;
        int r1 = nums.length - 1;

        while(l1 <= r1){
            int mid2 = (l1 + r1) / 2;
            if(nums[mid2] == target){
                return mid2;
            }else if(nums[mid2] < target){
                l1 = mid2 + 1;
            }else{
                r1 = mid2 - 1;
            }
        }
        return - 1;
    }
}