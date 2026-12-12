class MedianFinder {

    // int size = 0;
    // PriorityQueue<Integer> pq;
    //     PriorityQueue<Integer> pqRev;
    // int lastPopped  = 0;

    List<Integer>arr;

    public MedianFinder() {
    //     pq = new  PriorityQueue<Integer>();
    //     pqRev = new riorityQueue<Integer>((a,b)->return Integer.compare(b,a));
    // }
        arr = new LinkedList<Integer>();
    }
    
    public void addNum(int num) {
        // .add(num);
        // size+= 1;
        // pq.offer(num);
        // if(size %2 == 0){
        //     lastPopped = pq.poll();
        // }

        //BS - log(n) + insert
        int left = 0;
        int right = arr.size();

        while(left < right){
            int mid = left + (right-left)/2;
            if(arr.get(mid) <= num)left = mid+1;
            else right =mid;
        }

        // if(left)
        ListIterator<Integer> it = arr.listIterator(left);

// Inserts before index 2
        it.add(num);

        // arr.add(left,num);

    }
    
    public double findMedian() {

        int size = arr.size();
                if(size == 0) return 0;
        int low = (size-1)/2;
        int high = (size)/2;
        double ans =  (double)arr.get(low)/2 + (double)arr.get(high)/2;
        
        return ans;

        // int curr = pq.peek();
        // if(size %2 == 0){
            
        //     return (double)lastPopped/2 + (double)curr/2;
        //     // return ans;
        // }

        // return curr;
        //n size heap - heap push - (priority queue) - odd - pop
        // odd - top 
        // even - top + popped 

        // odd -> in 
        // even -> pop

        // return ans;
        //return median of all numbers so far 

        // int size = 
    }
}
