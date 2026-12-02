class Solution {
    public int[] productExceptSelf(int[] nums) {
        long[] left = new long[nums.length]; 
        long[] right = new long[nums.length];
        int[] ans = new int[nums.length];
        long mul = 1;
        for (int i = 0; i<nums.length; i++){
            mul = mul*nums[i];
            left[i] = mul;
        }
        mul = 1;
        for (int i= nums.length-1; i>=0; i--){
            mul = mul*nums[i];
            right[i] = mul;
        }

        for(int i = 0; i<nums.length; i++){
            int num_left = 1;
            int num_right = 1;
            if(i>0){
                num_left = (int)left[i-1];
            }
            if(i<nums.length-1){
                num_right = (int)right[i+1];
            }
            ans[i] = num_left * num_right;
        }

        return ans; 
    }
}  
