class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        
        int newArr[][] = new int[intervals.length][2];

        int start1 = intervals[0][0];
        int end1 = intervals[0][1];

        int k = 0;

        for (int i = 1; i < intervals.length; i++) {

            int start2 = intervals[i][0];
            int end2 = intervals[i][1];

            if (end1 >= start2) {
                end1 = Math.max(end1, end2);
                continue;
            } else {
                newArr[k][0] = start1;
                newArr[k][1] = end1;
                k++;

                start1 = start2;
                end1 = end2;
            }
        }

        newArr[k][0] = start1;
        newArr[k][1] = end1;
        k++;

        return Arrays.copyOf(newArr, k);
    }
}