class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        if(n == 1) return List.of(nums[0]);
        int count1 = 0;
        int count2 = 0;
        int e1 = Integer.MIN_VALUE, e2 = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(count1 == 0 && nums[i] != e2){
                count1 = 1;
                e1 = nums[i];
            }
            else if(count2 == 0 && nums[i] != e1){
                count2 = 1;
                e2 = nums[i];
            }
            else if(e1 == nums[i]) count1++;
            else if(e2 == nums[i]) count2++;
            else{
                count1--;
                count2--;
            }
        }
        count1 = count2 = 0;
        List<Integer> l = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(nums[i] == e1){
                count1++;
            } else if(nums[i] == e2){
                count2++;
            }
        }

        if(count1 >= ((n/3) + 1)){
            l.add(e1);
        }
        if(count2 >= ((n/3) + 1)){
            l.add(e2);
        }
        Collections.sort(l);
        return l;
    }
}