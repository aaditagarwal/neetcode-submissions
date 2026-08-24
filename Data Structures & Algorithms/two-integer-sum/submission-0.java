class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> ele = new HashMap<>();
        int[] output = {-1, -1};
        for(int i=0; i<nums.length; i++) {
            if(ele.containsKey(target - nums[i])){
                output[0] = ele.get(target-nums[i]);
                output[1] = i;
                return output;
            } else {
                if(!ele.containsKey(nums[i]))
                    ele.put(nums[i], i);
            }
        }
        return output;
    }
}
