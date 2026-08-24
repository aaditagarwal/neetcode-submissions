class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] productLeft = new int[nums.length];
        int[] productRight = new int[nums.length];

        productLeft[0] = nums[0];
        productRight[nums.length - 1] = nums[nums.length -  1];

        for(int i=1; i<nums.length-1; i++) {
            productLeft[i] = productLeft[i-1]*nums[i];
            productRight[nums.length-1-i] = productRight[nums.length-i]*nums[nums.length-1-i];
        }

        int[] output = new int[nums.length];
        output[0] = productRight[1];
        output[nums.length-1] = productLeft[nums.length-2];

        for(int i=1; i<nums.length-1; i++) {
            output[i] = productLeft[i-1] * productRight[i+1];
        }

        return output;
    }
}  
