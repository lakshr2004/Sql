class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int newArr[][] = new int[intervals.length + 1][2];

        int k = 0;
        int i = 0;

        // Step 1: Pehle newInterval ko correct position par insert karo
        while(i < intervals.length && intervals[i][0] < newInterval[0]) {

            newArr[k][0] = intervals[i][0];
            newArr[k][1] = intervals[i][1];
            k++;

            i++;
        }

        // New interval insert
        newArr[k][0] = newInterval[0];
        newArr[k][1] = newInterval[1];
        k++;

        // Baaki intervals insert karo
        while(i < intervals.length) {

            newArr[k][0] = intervals[i][0];
            newArr[k][1] = intervals[i][1];
            k++;

            i++;
        }


        // Step 2: Ab Merge Intervals wala logic
        int result[][] = new int[k][2];

        int start1 = newArr[0][0];
        int end1 = newArr[0][1];

        int j = 0;

        for(i = 1; i < k; i++) {

            int start2 = newArr[i][0];
            int end2 = newArr[i][1];

            if(end1 >= start2) {

                end1 = Math.max(end1, end2);

            } else {

                result[j][0] = start1;
                result[j][1] = end1;
                j++;

                start1 = start2;
                end1 = end2;
            }
        }

        // Last interval
        result[j][0] = start1;
        result[j][1] = end1;
        j++;

        return Arrays.copyOf(result, j);
    }
}