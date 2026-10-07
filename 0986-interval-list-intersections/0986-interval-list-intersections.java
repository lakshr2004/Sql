class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        int[][] newArr = new int[firstList.length + secondList.length][2];

        int j = 0;
        int i = 0;
        int k = 0;

        while(i < firstList.length && j < secondList.length) {

            int start1 = firstList[i][0];
            int end1 = firstList[i][1];

            int start2 = secondList[j][0];
            int end2 = secondList[j][1];

            if(start1 <= start2) {

                if(end1 >= start2) {

                    int start = Math.max(start1, start2);
                    int end = Math.min(end1, end2);

                    newArr[k][0] = start;
                    newArr[k][1] = end;
                    k++;
                }

            } else {

                if(end2 >= start1) {

                    int start = Math.max(start1, start2);
                    int end = Math.min(end1, end2);

                    newArr[k][0] = start;
                    newArr[k][1] = end;
                    k++;
                }
            }

            // Original end1/end2 se pointer move karo
            if(end1 <= end2) {
                i++;
            } else {
                j++;
            }
        }

        return Arrays.copyOf(newArr, k);
    }
}