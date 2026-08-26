class KthLargest {

    private PriorityQueue<Integer> heap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.heap = new PriorityQueue<>();
        this.k = k;

        for(int i=0; i<nums.length; i++) {
            if(this.heap.isEmpty() || this.heap.size() < this.k){
                this.heap.add(nums[i]);
            } else if(nums[i] > this.heap.peek()) {
                this.heap.poll();
                this.heap.add(nums[i]);
            }
        }
    }
    
    public int add(int val) {
        if(this.heap.isEmpty() || this.heap.size() < this.k) {
            this.heap.add(val);
            return this.heap.peek();
        }
        else if (val > this.heap.peek()) {
            this.heap.poll();
            this.heap.add(val);
        }

        return this.heap.peek();
    }
}
