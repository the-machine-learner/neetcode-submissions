class Solution {

    private String getNumStr(int len){
        String strLen;
        if(len <10){
            strLen = "00" + Integer.toString(len);
        }
        else if(len < 100){
            strLen = "0" + Integer.toString(len);
        }else{
            strLen = Integer.toString(len);
        }
        return strLen;
    }

    public String encode(List<String> strs) {
        
        StringBuilder sb = new StringBuilder();
        
        for( String str : strs){
            String delimiter = getNumStr(str.length());
            // System.out.println(delimiter);
            sb.append(delimiter);
            sb.append(str);        
        }

        String ans = sb.toString();
        // System.out.println(ans);
        return  ans;

    }

    public List<String> decode(String str) {
        System.out.println(str);
        int itr = 0;
        List<String> ans = new ArrayList<String> ();

        while( itr < str.length()){
            String subStrLen = str.substring(itr, itr+3);
            System.out.println(subStrLen);
            int subStrLenInt = Integer.parseInt(subStrLen);
            String subStr = str.substring(itr+3, itr + 3 + subStrLenInt);
            itr= itr + 3 + subStrLenInt;
            System.out.println(itr);
            ans.add(subStr);
        }

        return ans; 
    }
}
