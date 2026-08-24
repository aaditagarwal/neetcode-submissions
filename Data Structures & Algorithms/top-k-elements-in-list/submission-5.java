class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> freqK = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            freqK.put(nums[i], freqK.getOrDefault(nums[i],0) + 1);
        }

        PriorityQueue<Pair<Integer, Integer>> minHeap = new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());
        for(Map.Entry<Integer, Integer> freq : freqK.entrySet()) {
            if(minHeap.isEmpty() || minHeap.size() < k) {
                minHeap.add(new Pair<>(freq.getKey(), freq.getValue()));
            } else {
                Pair<Integer, Integer> peek = minHeap.peek();
                if(freq.getValue() > peek.getValue()) {
                    minHeap.remove();
                    minHeap.add(new Pair<>(freq.getKey(), freq.getValue()));
                }
            }
        }

        int[] output = new int[k];
        int i = 0;
        for(Pair<Integer, Integer> ele: minHeap) {
            output[i++] = ele.getKey();
        }

        return output;
    }
}
