class Solution {

    List<List<String>> ans = new ArrayList<>();


    public boolean isPalindrome(String str){
        
        int l = 0;
        int len = str.length();
        int r = len -1;
        if(len == 0)return false;
        while(l<r){
            if(str.charAt(l) == str.charAt(r)){
                l++;
                r--;
            }
            else return false;
        }
        return true;
    }

    public void dfs(String s, int start, List<String> prevSet){

        int sLen = s.length();
        int prevSetSize = prevSet.size();

        if(start == sLen){
            if(isPalindrome(prevSet.get(prevSetSize-1)))
            ans.add(prevSet);
            return;
        }
        
        StringBuilder sb = prevSetSize == 0 ? new StringBuilder() : new StringBuilder(prevSet.get(prevSetSize-1));
        // if( prevSetSize == 0){
        //     sb = new StringBuilder();
        // }
        // sb =  new StringBuilder(prevSet.get(prevSetSize-1));
        
        
        if(isPalindrome(sb.toString())){
            String subStr = s.substring(start,start+1);
            List<String> currSet = new ArrayList<String>(prevSet);
            currSet.add(subStr);
            dfs(s, start+1, currSet);
        }

        
        sb.append(s.charAt(start));
        
        if(prevSetSize-1 >= 0)
        prevSet.set(prevSetSize-1, sb.toString());
        else 
        prevSet.add(sb.toString());
        
        dfs(s, start+1, prevSet);
        
        

    }

    public List<List<String>> partition(String s) {
        // number a - 5
        // number b - 7
        // number c - 3
        // number d - 1

        dfs(s, 0, new ArrayList<String>());
        
        return ans;
        //for loop -
            //if found palindrome launch DfS from then on
        

    }
}
