class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int toRemove = distinct - k;
        if (toRemove <= 0) return 0;

        Arrays.sort(freq);

        int deletions = 0;
        int start = 26 - distinct;
        for (int i = start; i < start + toRemove; i++) {
            deletions += freq[i];
        }
        return deletions;
    }
}
