class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        int maxF = 0;
        int low = 0;
        int res = 0;

        for(int high = 0; high<s.length(); high++) {
            freq.put(s.charAt(high), freq.getOrDefault(s.charAt(high), 0) + 1);
            maxF = Math.max(maxF, freq.get(s.charAt(high)));

            while((high - low + 1 - maxF) > k) {
                freq.put(s.charAt(low), freq.get(s.charAt(low))-1);
                low++;
            }

            res = Math.max(res, (high-low+1));
        }

        return res;
    }
}
