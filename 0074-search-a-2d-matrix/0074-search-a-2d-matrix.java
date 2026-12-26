
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        // Part 1: Find the possible row
        int low = 0;
        int high = m - 1;
        int ans = -1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(matrix[mid][0] > target) {
                high = mid - 1;
            }
            else if(matrix[mid][n - 1] < target) {
                low = mid + 1;
            }
            else {
                ans = mid;
                break;
            }
        }

        // No possible row found
        if(ans == -1) {
            return false;
        }

        // Part 2: Binary Search in the selected row
        int low1 = 0;
        int high1 = matrix[ans].length - 1;

        while(low1 <= high1) {
            int mid1 = (low1 + high1) / 2;

            if(matrix[ans][mid1] == target) {
                return true;
            }
            else if(matrix[ans][mid1] > target) {
                high1 = mid1 - 1;
            }
            else {
                low1 = mid1 + 1;
            }
        }

        return false;
    }
}
