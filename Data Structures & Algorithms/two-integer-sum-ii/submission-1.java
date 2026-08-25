class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> elements = new HashMap<>();

        int[] output = new int[2];

        for(int i=0; i<numbers.length; i++) {
            if(elements.containsKey(target - numbers[i])){
                output[0] = elements.get(target - numbers[i]) + 1;
                output[1] = i + 1;
                return output;
            }
            else
                elements.put(numbers[i], i);
        }
        return output;
    }
}
