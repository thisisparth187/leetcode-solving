class Solution {
    public int subarraySum(int[] nums, int k) {
        int preSum = 0;
        int count = 0;
        HashMap<Integer, Integer> preMap = new HashMap<>();
        preMap.put(0,1);
        for(int i = 0; i < nums.length; i++){
            preSum += nums[i];
            if(preMap.containsKey(preSum - k)){
                count += preMap.get(preSum - k);
            }
            preMap.merge(preSum, 1, Integer::sum);
        }
        return count;
    }
}