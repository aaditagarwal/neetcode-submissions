class Solution {
    public boolean isPalindrome(String s) {
        
        String inp = s.replaceAll("[^a-zA-Z0-9]","");
        inp = inp.toLowerCase();
        System.out.println(inp);

        int low = 0, high = inp.length()-1;

        while(low < high) {
            if(inp.charAt(low) != inp.charAt(high)) return false;
            low++; high--;
        }
        return true;
    }
}
