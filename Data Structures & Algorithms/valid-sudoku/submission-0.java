class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Integer>[] rows = new HashSet[9];
        HashSet<Integer>[] cols = new HashSet[9];
        HashSet<Integer>[][] subBox = new HashSet[3][3];

        for (int i = 0; i<board.length; i++){
            for(int j = 0; j<board[i].length; j++){
                int currVal = Character.getNumericValue(board[i][j]);
                if(currVal <1 || currVal >9)continue;
                int subI = i/3;
                int subJ = j/3;

                if(rows[i] == null){
                    rows[i] = new HashSet<>();
                }
                else if(rows[i].contains(currVal)){
                    System.out.println(i + " " + j + " " + currVal + "row");
                    return false;
                } 
                
                if(cols[j] == null){
                    cols[j] = new HashSet<>();
                }
                else if(cols[j].contains(currVal)) {
                     System.out.println(i + " " + j + " " + currVal + "col");
                    return false;
                }
                if(subBox[subI][subJ] == null){
                    subBox[subI][subJ] = new HashSet<>();
                }
                else if(subBox[subI][subJ].contains(currVal)) {
                     System.out.println(i + " " + j + " " + currVal + "subBox");
                    return false;
                }
                rows[i].add(currVal);
                cols[j].add(currVal);
                subBox[i/3][j/3].add(currVal);
            }
        }

        return true;
    }
}
