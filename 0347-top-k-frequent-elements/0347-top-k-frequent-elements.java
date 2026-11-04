class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mpp = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            mpp.put(nums[i],mpp.getOrDefault(nums[i] ,0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> mpp.get(a) - mpp.get(b)
        );

        for(int num : mpp.keySet()){
            minHeap.offer(num);

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }

        return result;
        
    }
}