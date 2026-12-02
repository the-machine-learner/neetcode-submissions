class Solution {
    public int[] twoSum(int[] nums, int target) {
        //hash map with list 
        //create hash map
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        //iterate thtough the nums
        for (int i=0; i<nums.length; i++){
            if(!map.containsKey(nums[i]))
                map.put(nums[i], new ArrayList<>(Arrays.asList(i)));
            else
                map.get(nums[i]).add(i);
        }
        //use contains and iterate 
        for(int num1 = 0; num1<nums.length; num1++){ 
            Integer num2;
            if(map.containsKey(target-nums[num1])){
                ArrayList<Integer> arrNum2 = map.get(target-nums[num1]);
                num2= arrNum2.get(0);

                //check for same ans
                if(num1 != num2)
                    return new int [] {num1, num2};

                if(num2==num1 && arrNum2.size() > 1){
                    num2 = arrNum2.get(1);
                    return new int [] {num1, num2};
                }


            }
        }
        return new int [] {-1, -1};        
        
    }
}
