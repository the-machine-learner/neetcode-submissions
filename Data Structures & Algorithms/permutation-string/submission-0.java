class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //string 
        //a xor b xor c 
        int back = 0;
        int fwd = 0;
        HashMap<Character,Integer> targetMap = new HashMap();
        HashMap<Character,Integer> currentMap = new HashMap();
        // convert s1 to map
        for(char curr: s1.toCharArray()){
            targetMap.put(curr, targetMap.getOrDefault(curr, 0)+1);
        }
        int s2Len = s2.length();
        int s1Len = s1.length();
        while(fwd < s2Len){
            char fwdChar = s2.charAt(fwd);
            currentMap.put(fwdChar,currentMap.getOrDefault(fwdChar, 0)+1);
            //if unidentified char / count increases bring the rear fwd ...
            if(targetMap.getOrDefault(fwdChar,0) == 0){
                
                while(back <= fwd){
                    currentMap.put(s2.charAt(back), currentMap.get(s2.charAt(back))-1);
                    back++;
                }
            }else if(currentMap.getOrDefault(fwdChar,0) > targetMap.getOrDefault(fwdChar,0)){
                while(currentMap.getOrDefault(fwdChar,0) > targetMap.getOrDefault(fwdChar,0)){
                    currentMap.put(s2.charAt(back), currentMap.get(s2.charAt(back))-1);
                    back++;
                }
            }
            // if(!currentMap.containsKey(fwdChar)){
            //     currentMap.put(fwdChar,1);
            // }else{
            //     currentMap.put(fwdChar, currentMap.get(fwdChar)+1);
            // }
            // if s1.length is equal to gap return true 
            if(fwd - back + 1 == s1Len) 
                return true;
            
            fwd++;
        }

        return false;
    }
}
