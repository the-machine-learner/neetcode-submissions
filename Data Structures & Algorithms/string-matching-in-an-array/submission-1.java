class Solution {


    // do the string matching
private boolean algoKMP(String sup, String sub) {

    // // Creating LPS array
    // int[] card = new int[sub.length()];

    // int i = 1;
    // int len = 0;
    // int n = sub.length();

    // while (i < n) {

    //     if (sub.charAt(i) == sub.charAt(len)) {
    //         len++;
    //         card[i] = len;
    //         i++;
    //     }
    //     else {
    //         if (len != 0) {
    //             len = card[len - 1];
    //         }
    //         else {
    //             card[i] = 0;
    //             i++;
    //         }
    //     }
    // }

    // // Matching
    // int m = sup.length();
    // len = 0;
    // i = 0;

    // while (i < m) {

    //     if (sup.charAt(i) == sub.charAt(len)) {
    //         len++;
    //         i++;

    //         if (len == n) return true;
    //     }
    //     else {
    //         if (len != 0) {
    //             len = card[len - 1];
    //         }
    //         else {
    //             i++;
    //         }
    //     }
    // }

    // return false;

    return sup.contains(sub);

}

       
    public List<String> stringMatching(String[] words) {
        //sort by size 

        Arrays.sort(words, (a , b) -> {return Integer.compare(a.length(), b.length());});

        for(String word: words){
            System.out.println(word);
        }

        // do the string matching 
        List<String> ans = new ArrayList<String>();


        for(String word: words){
            int l = 0;
            int r = words.length-1;

            while(l<=r){
                // if(l==r)break;
                int mid = l + (r-l)/2;
                if(words[mid].length() < word.length()) l = mid + 1;
                else r = mid - 1;
            }

            for(int i = l; i<words.length; i++){
                if(!word.equals(words[i]) && algoKMP(words[i], word)){
                    ans.add(word);
                    break;
                }
            }


        }

        return ans;
    }
}