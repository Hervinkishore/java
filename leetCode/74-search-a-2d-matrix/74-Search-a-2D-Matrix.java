class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int start = 0;
        int end = matrix.length - 1;
        
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int rowLen = matrix[mid].length;
            
            if (matrix[mid][0] <= target && matrix[mid][rowLen - 1] >= target) {
                int left = 0, right = rowLen - 1;
                while (left <= right) {
                    int colMid = left + (right - left) / 2;
                    if (matrix[mid][colMid] == target) return true;
                    else if (matrix[mid][colMid] < target) left = colMid + 1;
                    else right = colMid - 1;
                }
                return false;
            } else if (matrix[mid][rowLen - 1] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return false;
    }
}