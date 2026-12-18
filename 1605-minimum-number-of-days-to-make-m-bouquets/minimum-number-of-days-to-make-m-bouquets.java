class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if((long)m*k > n) return -1;
        int min = Integer.MAX_VALUE;
        int max = 0;
        for(int i = 0; i < n; i++){
            min = Math.min(min, bloomDay[i]);
            max = Math.max(max, bloomDay[i]);
        }

        int count = 0, bloom = 0;

        while(min <= max){
            int mid = min + (max - min) / 2;
            count = 0;
            bloom = 0;
            for(int i = 0; i < n; i++){
                if(bloomDay[i] <= mid){
                    count++;
                } else {
                    bloom += count / k;
                    count = 0;
                }
            }
            bloom += count / k;
            if(bloom >= m){
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return min;
    }
}