class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<ArrayList<Integer>, ArrayList<String>> anagrams = new HashMap<>();
        for(int i=0; i<strs.length; i++) {
            ArrayList<Integer> chars = new ArrayList<>(Collections.nCopies(26, 0));
            for(int j=0; j<strs[i].length(); j++) {
                chars.set(strs[i].charAt(j) - 'a', chars.get(strs[i].charAt(j) - 'a')+1);
            }
            if(anagrams.containsKey(chars)) {
                ArrayList<String> temp = anagrams.get(chars);
                temp.addLast(strs[i]);
                anagrams.put(chars, temp);
            } else {
                anagrams.put(chars, new ArrayList<String>(Collections.nCopies(1, strs[i])));
            }
        }

        List<List<String>> output = new ArrayList<>();
        for(Map.Entry<ArrayList<Integer>, ArrayList<String>> it: anagrams.entrySet()) {
            output.addLast(it.getValue());
        }

        return output;
    }
}
