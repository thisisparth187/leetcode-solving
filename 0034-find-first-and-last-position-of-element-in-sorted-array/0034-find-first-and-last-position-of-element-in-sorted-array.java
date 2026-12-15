class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length == 0) return new int[]{-1, -1};
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        int lb = n;
        int ub = n;

        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] >= target){
                lb = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        low = 0;
        high = n - 1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] > target){
                ub = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        if(lb == n || nums[lb] != target ) return new int[]{-1, -1};
        return new int[]{lb, ub-1};
    }
}