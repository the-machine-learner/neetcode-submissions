class Solution {
    public int findMin(int[] nums) {
        // the point where a[i+1] < a[i]

        int left = 0;
        int right = nums.length-1;

        while(left < right && left < nums.length-1){
            int mid = left + (right-left)/2;
            if(nums[left] < nums[mid] && nums[mid] < nums[right]){
                return nums[left];
            }

            if(nums[mid] > nums[right]){
                left = mid+1;
            }
            else{
                right = mid;
            }

        }

        return nums[right];
    }
}
