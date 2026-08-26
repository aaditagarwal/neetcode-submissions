class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        int maxLength = 0;
        int low = 0;
        for(int high=0; high<s.length(); high++) {
            if(freq.containsKey(s.charAt(high))) {
                low = Math.max(low, freq.get(s.charAt(high)) + 1);
            }
            freq.put(s.charAt(high), high);
            maxLength = Math.max(maxLength, (high - low + 1));
        }
        return maxLength;
    }
}