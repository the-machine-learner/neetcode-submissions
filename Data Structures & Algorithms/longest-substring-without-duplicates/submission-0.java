class Solution {
    public int lengthOfLongestSubstring(String s) {
        char c;
        int [] inSubStr = new int [256];

        int back = 0;
        int front = 0;
        int ans = 0;

        while(front < s.length()){
            int font_int = (int) s.charAt(front);

            if(inSubStr[font_int] != 0){
                while(inSubStr[font_int] != 0 && back <= front){
                    int back_int = (int) s.charAt(back);
                    inSubStr[back_int]--;
                    back++;
                }
            }
            inSubStr[font_int]++;
            ans = Math.max(front - back+1, ans);
            front++;
        }
        
        return ans;
    }
}
