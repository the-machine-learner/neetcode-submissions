
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        for (var num: nums){
            set.add(num);
        }
        if (set.size() < nums.length)
            return true;
        
        return false;
    }
}