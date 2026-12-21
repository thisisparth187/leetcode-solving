class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix.length;
        int c = matrix[0].length;
        int n = r * c;

        int low = 0, high = n - 1;
        while(low <= high){
            int mid = (low + high) / 2;
            r = mid/matrix[0].length;
            c = mid%matrix[0].length;
            if(matrix[r][c] == target){
                return true;
            } else if(matrix[r][c] < target) {
                low = mid + 1;
            } else high = mid - 1;
        } 
        return false;
    }
}