class Solution {

    //node class

    public void swap (ArrayList<Integer> nums, int i, int j){
        int temp = nums.get(i);
        nums.set(i,nums.get(j));
        nums.set(j,temp);
    }

    // add to the heap  - func 
    public void addToHeap(ArrayList<Integer> heap, int idx, int[] nums){
        heap.add(idx);
        int itr = heap.size()-1;
        while(itr > 0){
            int parent = (itr-1)/2;
            if(nums[heap.get(parent)] < nums[heap.get(itr)])
            swap(heap, parent, itr);
            itr = parent;
        }
    }
    // remove from the heap - func 
    public void removeFromHeap(ArrayList<Integer> heap, int [] nums){
        swap(heap, 0, heap.size()-1);
        heap.remove(heap.size()-1);
        int itr = 0;
        while(itr*2 + 1 <= heap.size()-1){
            int left = itr*2 + 1;
            int right = itr*2 + 2;

            int current = itr;
            
            if(nums[heap.get(left)] > nums[heap.get(current)]) current = left;
            if(right <= heap.size()-1 && nums[heap.get(right)] > nums[heap.get(current)]) current = right;

            if(current == itr) break;
            
            swap(heap, current, itr);
            itr = current;

        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        
        ArrayList<Integer> heap = new ArrayList<>();
        int [] ans = new int[nums.length+1 - k];
        //heap add
        for(int i = 0; i<nums.length; i++){
            addToHeap(heap, i, nums);
            if(i>=k-1){
                while(heap.get(0) <= i-k){
                    removeFromHeap(heap, nums);
                }
                ans[i+1-k] = nums[heap.get(0)];
            }
        }
        return ans;

    }
}
