class Solution {
    public int[] twoSum(int[] numbers, int target) {


        int start = 0;
        int numbersLen = numbers.length;
        int end = numbers.length - 1;
        // while(end < numbersLen){
        //     sum = numbers[start] + numbers[end];
            
        //     if(sum == target)return new int[] {start+1, end+1};

        //     while(sum > target && start < end){
        //         sum = numbers[start] + numbers[end];
        //         start++;

        //         if(sum == target)return new int[] {start+1, end+1};
        //     }
            
        //     end++;

        // }
        while(start < end){
            int sum = numbers[start] + numbers[end];
            if(target == sum) return new int[] {start+1, end+1};

            if(sum > target){
                end--;
            } else{
                start++;
            }
        }

        return new int [] {0,0};
    }
}
