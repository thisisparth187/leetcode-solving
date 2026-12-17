class Solution {

    
    public int smallestDivisor(int[] nums, int threshold) {

        int max = 0;
        for(int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);
        }    

        int low = 1;
        int high = max;
        int sum = 0;
        int ans = 1;
        while(low <= high){
            int mid = (low + high) / 2;
            sum = 0;
            for(int i = 0; i < nums.length; i++){
                sum += Math.ceil((double)nums[i]/mid);
            }

            if(sum<=threshold){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;

    }
}