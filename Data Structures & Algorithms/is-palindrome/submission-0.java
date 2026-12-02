class Solution {

    final static int ASCII_A = (int)'a';

    final static int ASCII_Z = (int)'z';

    final static int ASCII_0 = (int)'0';

    final static int ASCII_9 = (int)'9';

    private boolean isAplhaNumeric(char c){
        int cAscii = (int) c;

        if((cAscii >= ASCII_A && cAscii <= ASCII_Z) || (cAscii >= ASCII_0 && cAscii <= ASCII_9)) return true;
        return false;

    }

    public boolean isPalindrome(String s) {
        // int a = (int)'a';
        // char z = 'z';

        // char zero = '0';
        // char nine = '9';
        
        // System.out.println(s);
        // System.out.println(a);
        // System.out.println((int)z);
        // System.out.println((int)zero);
        // System.out.println((int)nine);
        // return false;

        s = s.toLowerCase();
        char[] sChar  = s.toCharArray();
        
        int start = 0;
        int end =  sChar.length-1;       

        while(start<end){
            while( start<end && !this.isAplhaNumeric(sChar[start])){
                start++;
            }

            while(start<end && !this.isAplhaNumeric(sChar[end])){
                end--;
            }
            
            if(start<end && sChar[start] != sChar[end]) return false;

            start++;
            end--;
        }

        return true;
    }
}
