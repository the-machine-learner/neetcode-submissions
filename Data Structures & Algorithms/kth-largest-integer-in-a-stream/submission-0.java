class KthLargest {

    private PriorityQueue<Integer> minHeap;
    private int k; 

    public KthLargest(int k, int[] nums) {
        
        //min heap - k size
        this.k = k;
        minHeap = new PriorityQueue<>();
        //the top will be always the kth smallest number, as smaller than it will be removed ... larger part of heap
        //for loop for insertion and size maintenance
        for(int num : nums){
            minHeap.offer(num);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }
        
    }
    
    public int add(int val) {
        minHeap.offer(val);
        //create a max heap of size k, prune smaller values than k  
        if(minHeap.size() > k){
                minHeap.poll();
            }

        return minHeap.peek();
    }
}
