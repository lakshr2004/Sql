class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = piles[0];
        for(int i = 1 ; i < piles.length  ; i++){
            if(piles[i] > high){
                high = piles[i];
            }
        }

        int ans = 0;
        while(low <= high){
            int guess = (low + high) / 2;
            long hours = 0;
           
            for(int i = 0 ; i < piles.length ; i++){
                hours += ((long)piles[i] + guess - 1) / guess;
            }

            if(hours <= h){
                ans = guess;
                high = guess - 1;
            }else{
                low = guess + 1;
            }
        }
        return ans;
    }
}