class Solution {
    public int characterReplacement(String s, int k) {
        
        //queue inset the char replaced - ab
        // A - 2 6 8
        // B - 

        //hash table ... 

        //sliding window

        // historical maxmum frequency

        // maintain the window as per constraints 

        // update the window if needed 
        
        HashMap<Character, Integer> map = new HashMap();
        int maxLen = 0;
        int maxF = 0;
        int l = 0;
        int res = 0;
        for( int r = 0; r<s.length(); r++){
            char currChar = s.charAt(r);
            if(map.containsKey(currChar)){
                map.put(currChar, map.get(currChar)+1);
            }else{
                map.put(currChar, 1);
            }
            maxF = Math.max(map.get(currChar), maxF);

            while( (r - l + 1) - maxF > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
