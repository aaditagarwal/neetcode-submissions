class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        Set<List<Integer>> opset = new HashSet<>();

        for(int i=0; i<nums.length-2; i++) {
            int low = i+1, high = nums.length - 1;
            while(low<high) {
                int target = nums[i] + nums[low] + nums[high];
                if(target == 0){
                    opset.add(new ArrayList<>(List.of(nums[i], nums[low], nums[high])));
                    low++;
                    high--;
                }
                else{
                    if(target > 0) high--;
                    else low ++;
                }
            }
        }

        List<List<Integer>> output = new ArrayList<>();
        for(List<Integer> entry : opset){
            output.addLast(new ArrayList<>(entry));
        }

        return output;
    }
}
