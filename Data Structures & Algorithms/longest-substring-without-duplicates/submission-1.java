class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> freq = new HashSet<>();
        int maxLength = 0;
        int low = 0, high = 0;
        while(high<s.length() && (low<=high)) {
            if(!freq.contains(s.charAt(high))) {
                freq.add(s.charAt(high));
                high++;
                maxLength = Math.max(maxLength, (high-low));
            } else {
                while(freq.contains(s.charAt(high))) {
                    freq.remove(s.charAt(low));
                    low++;
                }
            }
        }
        return maxLength;
    }
}