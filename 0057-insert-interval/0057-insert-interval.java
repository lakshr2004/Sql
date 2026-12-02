import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        // Step 1: Add all intervals into new array
        int newArr[][] = new int[intervals.length + 1][2];

        for(int i = 0; i < intervals.length; i++) {
            newArr[i][0] = intervals[i][0];
            newArr[i][1] = intervals[i][1];
        }

        // Add new interval
        newArr[intervals.length][0] = newInterval[0];
        newArr[intervals.length][1] = newInterval[1];

        // Step 2: Sort intervals
        Arrays.sort(newArr, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 3: Merge intervals
        int result[][] = new int[newArr.length][2];

        int start1 = newArr[0][0];
        int end1 = newArr[0][1];

        int j = 0;

        for(int i = 1; i < newArr.length; i++) {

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

        // Store last interval
        result[j][0] = start1;
        result[j][1] = end1;
        j++;

        return Arrays.copyOf(result, j);
    }
}