class Solution {

    List<List <Integer> > ans = new ArrayList<>();

    private void dfs(int idx, int[] candidates, int target, List<Integer> preMade){
        //for loop ... put num in arr
        int length = candidates.length;
        for(int i = idx; i < length; i++){
            int candidate = candidates[i];
            //if sum is less dfs continues
            if(candidate < target){
                List<Integer> copy = new ArrayList<Integer>(preMade);
                copy.add(candidate);
                dfs(i+1, candidates, target-candidate, copy);
                while( i < length-1){
                    if(candidates[i] == candidates[i+1]){
                        i++;
                    }else{
                        break;
                    }
                }
            }
            //equal added to ans
            else if(candidate == target){
                List<Integer> copy = new ArrayList<Integer>(preMade);
                copy.add(candidate);
                ans.add(copy);
                break;
            }else{
                //all subsequent are greater only
                break;
            } 
               
        }  

    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        Arrays.sort(candidates);

        dfs(0, candidates, target, new ArrayList<Integer>());

        return ans;    
    }
}