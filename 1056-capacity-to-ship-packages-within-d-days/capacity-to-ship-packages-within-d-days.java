class Solution {
    private int calcDays(int[] w, int cap) {
        int days = 1, load = 0, n = w.length;
        for (int i = 0; i < n; i++) {
            if (load + w[i] > cap) {
                days++;
                load = w[i];
            } else {
                load += w[i];
            }
        }
        return days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0, n = weights.length;
        for (int i = 0; i < n; i++) {
            low = Math.max(low, weights[i]); // Must fit the heaviest package
            high += weights[i];              // Max capacity needed is total sum
        }

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int daysReq = calcDays(weights, mid);

            if (daysReq <= days) {
                ans = mid;
                high = mid - 1; // Valid capacity; try to find a smaller one
            } else {
                low = mid + 1;  // Too small; need more capacity
            }
        }
        return ans;
    }
}
