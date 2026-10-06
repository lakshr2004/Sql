class Solution {

    public long hours(int[] a, int n, int speed) {
        long h = 0;

        for(int i = 0; i < n; i++) {
            h += a[i] / speed;

            if(a[i] % speed != 0) {
                h++;
            }
        }

        return h;
    }

    public int minEatingSpeed(int[] a, int guard) {

        int n = a.length;

        int low = 1;
        int high = 0;

        for(int x : a) {
            high = Math.max(high, x);
        }

        int res = -1;

        while(low <= high) {

            int guess = low + (high - low) / 2;

            long hour = hours(a, n, guess);

            if(hour > guard) {
                low = guess + 1;
            }
            else {
                res = guess;
                high = guess - 1;
            }
        }

        return res;
    }
}