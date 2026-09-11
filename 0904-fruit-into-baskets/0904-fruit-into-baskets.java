class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int low = 0;
        int high = 0;
        int res = Integer.MIN_VALUE;
        int size = 0;


        while(high < fruits.length){
            mpp.put(fruits[high], mpp.getOrDefault(fruits[high], 0) + 1);
            high++;
            while(mpp.size() > 2){
                int leftFruit = fruits[low];
                mpp.put(leftFruit, mpp.get(leftFruit) - 1);

                if(mpp.get(leftFruit) == 0){
                    mpp.remove(leftFruit);
                }
                low++;
            }
            size = high - low;
            res = Math.max(size,res);
        }
        return res;
    }
}