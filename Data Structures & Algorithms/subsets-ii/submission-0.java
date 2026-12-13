class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        // [] 
        // resSize = 1
        // prevStart = 0 
        // j = 0
        // prevStart = 0 
        // resSize = 2


        // [],[1]  
        // resSize = 2
        // j = 0
        // prevStart = 0 
        // resSize = 2


        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<Integer>());
        int length = nums.length;
        int prevStart = 0;
        for(int i = 0; i<length; i++){
            int resSize = res.size();
            int j = 0;
            if(i >0 && nums[i] == nums[i-1])j = prevStart;
            prevStart = resSize;
            while( j<resSize){
                List<Integer> curr = new ArrayList<Integer>(res.get(j));
                curr.add(nums[i]);
                res.add(curr);
                j++;
            }
        }

        return res;
    }
}
