class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();

        for (int i = 0; i < k; i++) {
            maxHeap.offer(nums[i]);
        }
        
        for(int j = k  ; j < nums.length ; j++){
            if(maxHeap.peek() < nums[j]){
                maxHeap.poll();
                maxHeap.offer(nums[j]);
            }
        }
        return maxHeap.peek();
    }
}