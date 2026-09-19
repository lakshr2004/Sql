class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxsum = nums[0];
        int minsum = nums[0];

        int maxAns = nums[0];
        int minAns = nums[0];

        int total = nums[0];

        for (int i = 1; i < nums.length; i++) {
            total += nums[i];

            int v1 = maxsum + nums[i];
            int v2 = minsum + nums[i];
            int v3 = nums[i];

            maxsum = Math.max(v1, v3);
            minsum = Math.min(v2, v3);

            maxAns = Math.max(maxAns, maxsum);
            minAns = Math.min(minAns, minsum);
        }

        if (maxAns < 0) {
            return maxAns;
        }

        int circular = total - minAns;

        return Math.max(maxAns, circular);
    }
}