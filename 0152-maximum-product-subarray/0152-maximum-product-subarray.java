class Solution {
    public int maxProduct(int[] nums) {
        int ans = nums[0];
        int minbest = nums[0];
        int maxbest = nums[0];

        for(int i = 1 ; i < nums.length ; i++ ){
            int v1 = minbest * nums[i];
            int v2 = nums[i];
            int v3 = maxbest * nums[i];

            maxbest = Math.max(v1, v2);
            maxbest = Math.max(maxbest, v3);

            minbest = Math.min(v1, v2);
            minbest = Math.min(minbest, v3);

            ans = Math.max(maxbest,ans);
        }
        return ans;
    }
}