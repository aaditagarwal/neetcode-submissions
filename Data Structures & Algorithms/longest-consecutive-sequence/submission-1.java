class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0)
            return 0;

        Set<Integer> elements = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            elements.add(nums[i]);
        }

        int count;
        int maxCount = 1;
        boolean flag = true;
        for(int i=0;i<nums.length; i++) {
            if(!elements.contains(nums[i]-1)) {
                count = 1;
                for(int t=1; t<nums.length; t++) {
                    if(elements.contains(nums[i]+t)){
                        count++;
                        maxCount = Math.max(maxCount, count);
                    } else {
                        break;
                    }
                }
            }
        }

        return maxCount;
    }
}
