class Solution {
    
    private int bs(int []nums, int l, int r, int target){

        while(l <= r){
             System.out.println(l +" lr " + r);
            int mid = l + (r-l)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] >  target)r = mid - 1;
            else l = mid + 1;
        }

        return -1;
    }
    
    public int search(int[] nums, int target) {
        
        // DO SEGMENT BS
        int left = 0;
        int numsLen = nums.length;
        int right = numsLen - 1;
        
        if(numsLen == 1)return nums[0] == target ? 0 : -1;

        while(left < right && left < numsLen){
        System.out.println(left +" " + right);
        int [][] segments = new int[2][2];
        int mid = left + (right - left) / 2;
        // LEFT - MID
        segments[0][0] = left;
        segments[0][1] = mid; 
        // MID+1 , RIGHT
        segments[1][0] = mid+1;
        segments[1][1] = right;

        //if not reset bs was done on both seg
        left = right;

        //FOR BOTH SEGMENTS
        for(int[] segment: segments){
            
            // IF SORTED SEGMENT
            if(nums[segment[0]] < nums[segment[1]]){ 
                if(target >= nums[segment[0]] && target <= nums[segment[1]]){
                    // LOOK IF ANS IN IT IT'S RANGE - BS - RETURN IF FOUND 
                    int probAns = bs(nums, segment[0], segment[1], target);
                    return probAns;
                }

            }else{
                // ELSE NON SORTED SEGEMNT ... LOOK FOR ANS IN IT
                // ANS CAN BE AT THE LIMITS OF THE SEGMENT
                if(target == nums[segment[0]]) return segment[0];
                else if(target == nums[segment[1]]) return segment[1];
                // UPDATE LIMITS - INVESTIGATE THE SEGMENT
                left = segment[0];
                right = segment[1];
            }
            
            }
        }
        return -1;
    }
}
