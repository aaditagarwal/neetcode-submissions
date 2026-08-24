class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap <Character, Integer> freqMap = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            Character a = s.charAt(i);
            if(freqMap.containsKey(a)){
                freqMap.replace(a, freqMap.get(a) + 1);
            }
            else{
                freqMap.put(a,1);
            }
        }

        for(int i=0; i<t.length(); i++) {
            Character b = t.charAt(i);
            if(freqMap.containsKey(b)){
                int temp = freqMap.get(b) - 1;
                if(temp == 0) {
                    freqMap.remove(b);
                } else {
                    freqMap.replace(b, temp);
                }
            } else {
                return false;
            }
        }
        if(freqMap.isEmpty()) return true;
        else return false;
    }
}
