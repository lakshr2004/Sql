class Solution {
    public int[] searchRange(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        int first = -1;
        int last = -1;

        // First occurrence
        while(left <= right) {

            int mid = (right + left) / 2;

            if(nums[mid] < target) {
                left = mid + 1;
            }
            else if(nums[mid] > target) {
                right = mid - 1;
            }
            else {
                first = mid;
                right = mid - 1;
            }
        }

        // Reset
        left = 0;
        right = nums.length - 1;

        // Last occurrence
        while(left <= right) {

            int mid = (right + left) / 2;

            if(nums[mid] < target) {
                left = mid + 1;
            }
            else if(nums[mid] > target) {
                right = mid - 1;
            }
            else {
                last = mid;
                left = mid + 1;
            }
        }

        return new int[]{first, last};
    }
}