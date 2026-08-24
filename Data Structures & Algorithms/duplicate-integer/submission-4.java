class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet <Integer> uniqueEle = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            if(uniqueEle.contains(nums[i])) return true;
            uniqueEle.add(nums[i]);
        }
        return false;
    }
}