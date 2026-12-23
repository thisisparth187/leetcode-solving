class Solution {
    
    private int func(int[] arr, int maxSum){
        int elem = 1, sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(sum + arr[i] <= maxSum) sum += arr[i];
            else {
                sum = arr[i];
                elem++;
            }
        }
        return elem;
    }


    public int splitArray(int[] nums, int k) {
        int low = 0, high=0, n = nums.length;
        for(int i = 0; i < n; i++){
            if(low < nums[i]) low = nums[i];
            high+=nums[i];
        }

        while(low <= high){
            int mid = (low + high)/ 2;
            int maxSum = func(nums, mid);
            if(maxSum > k) low = mid + 1;
            else high = mid - 1;
        }

        return low;
    }

}