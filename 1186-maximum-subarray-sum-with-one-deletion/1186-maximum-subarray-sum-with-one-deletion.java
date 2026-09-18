class Solution {
    public int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete = 0;
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int v1 = noDelete + arr[i];
            int v2 = arr[i];

            int v3 = oneDelete + arr[i];
            int v4 = noDelete;

            oneDelete = Math.max(v3, v4);
            noDelete = Math.max(v1, v2);

            result = Math.max(result, Math.max(noDelete, oneDelete));
        }

        return result;
    }
}