class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    private void dfs(int [] nums, Set<Integer> covered, List<Integer> current){
        //if length of covered is equal to nums add to ans and return
        if(covered.size() == nums.length){
            ans.add(current);
            return;
        } 

        //iterate over nums
        for(int num: nums){
            //if not covered  
            if(!covered.contains(num)){
                //pass copy of current arr and covered to dfs by adding to them
                Set<Integer> coveredCopy = new HashSet<>(covered);
                coveredCopy.add(num);
                List<Integer> currentCopy = new ArrayList<>(current);
                currentCopy.add(num);
                dfs(nums,coveredCopy,currentCopy);
            }
        } 
         
    }


    public List<List<Integer>> permute(int[] nums) {
        
        dfs(nums, new HashSet<>(), new ArrayList<>());

        return ans;
    }
}
