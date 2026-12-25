class Solution {
    private int func(int arr[]){
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }
        return max;
    }
    public int[] findPeakGrid(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        if(n==1 && m==1) return new int[] {0,0};
        int low = 0, high = n-1;
        while(low <= high){
            int mid = (low + high) / 2;
            int max = func(mat[mid]);

            int top = mid == 0 ? -1 : mat[mid-1][max];
            int bottom = mid == n-1 ? -1 : mat[mid+1][max];

            if(mat[mid][max] > top && mat[mid][max] > bottom){
                return new int[] {mid, max};
            } else if(mat[mid][max] < top){
                high = mid - 1;
            } else low = mid + 1;
        }
        return new int[] {-1, -1};
    }
}