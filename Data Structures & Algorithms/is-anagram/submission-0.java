class Solution {
    
    private int ALP_SIZE = 26;
    private int A_ASCII = 97;

    public boolean isAnagram(String s, String t) {
        int [] sc = new int[ALP_SIZE];
        int [] tc = new int[ALP_SIZE];
        //lowercase 
        for (char c: s.toCharArray()){
            int curr = c;
            curr = curr - A_ASCII;
            sc[curr]++;
        }
        for (char c: t.toCharArray()){
            int curr = c;
            curr = curr - A_ASCII;
            tc[curr]++;
        }

        for (int itr = 0; itr<ALP_SIZE; itr++){
            if(sc[itr] != tc[itr])
                return false;
        }
        return true;
    }
}
