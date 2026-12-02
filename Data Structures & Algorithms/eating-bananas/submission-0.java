class Solution {


    private boolean isValid(int [] piles, int eatCapacity, int h){
        int counter = 0;
        for( int pile : piles){
            counter += (int) Math.ceil((double)pile / eatCapacity);
        }

        return counter <= h;
    }

    public int minEatingSpeed(int[] piles, int h) {
        

        int end = Integer.MAX_VALUE;
        int start = 1;

        while(start < end){
            
            int mid = start + (end - start)/2;
            if(isValid(piles, mid, h)){
                end = mid;
                // System.out.println(end);
            } 
            else 
                start = mid+1;
        }

        return end; 
    }
}
