class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> mpp = new HashMap<>();
        for(int i = 0 ; i < words.length; i++){
            mpp.put(words[i] , mpp.getOrDefault(words[i] , 0) + 1);
        }
        PriorityQueue<String> minHeap = new PriorityQueue<>((a, b) -> {
    if (mpp.get(a).equals(mpp.get(b))) {
        return b.compareTo(a);
    }
    return mpp.get(a) - mpp.get(b);
});

        for(String s : mpp.keySet()){
            minHeap.offer(s);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }
List<String> result = new ArrayList<>();

while (!minHeap.isEmpty()) {
    result.add(minHeap.poll());
}

Collections.reverse(result);

return result;

    }
}