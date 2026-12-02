class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int nLen = nums.length-1;
        int end = nLen;

        while(start<=end && end <= nLen){
            int mid = start + (end-start)/2;
            int midVal = nums[mid];
            // System.out.println(mid);
            if(midVal == target) return mid;
            else if(midVal > target) end = mid-1;
            else start = mid + 1;
        }

        return -1;

    }
}
