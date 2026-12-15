class Solution {

        List<String> ans = new ArrayList();
        Map<Integer, List<String>> dialpad = new HashMap<>();
        //dfs - string , index , string, 
        private void dfs(String digits, int idx, String currentStr){
            
            //keep on adding adding till length matches and add to ans
            if(idx == digits.length()){
                ans.add(currentStr);
                return;
            }
            
            //dfs on each option - 
            List<String> currSet = dialpad.getOrDefault((int)digits.charAt(idx)- (int)'0', new ArrayList());
            for(String currChar: currSet){
                String toSend = currentStr + currChar;
                dfs(digits, idx+1, toSend);
                // System.out.println(toSend);
            }   
            
        }

        private void constructDialpad(){
            
            int start = (int)'a';
            for(int i = 2; i<=9; i++){
                List<String> tempList = new ArrayList<>();
                int limit = (i == 7) || (i == 9) ? 4 : 3;
                for(int ctr = 0; ctr < limit; ctr++){
                    char currChar = (char)start;
                    tempList.add(Character.toString(currChar));
                    start++;
                }
                System.out.println(i + " " + tempList.toString());
                dialpad.put(i,tempList);
            }

            return;
        }

    public List<String> letterCombinations(String digits) {
            
            if(digits.length() == 0)return ans;

            constructDialpad();
                        //dfs on each option - 
                        // System.out.println((int)digits.charAt(0)- (int)'0');
            // List<String> currSet = dialpad.get((int)digits.charAt(0)- (int)'0');
            // List<String> currSet = dialpad.getOrDefault((int)digits.charAt(0), new ArrayList());
            // String currentStr = "";
            // for(String currChar: currSet){
            //     String toSend = currentStr + currChar;
            //     System.out.println(toSend);
            // }  

            dfs(digits, 0, "");
            return ans;
    }
}
