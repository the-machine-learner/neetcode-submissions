class Solution {

    int tempVal = 0;
    class Changer {
        private int row;
        private int col;

        Changer(int row, int col){
            this.row = row;
            this.col = col;
        }

        public int getRow(){
            return this.row;
        }

        public int getCol(){
            return this.col;
        }

    }

    private void dfs(int[][] grid, boolean [][] visited, int row, int col){
        
        int rows = grid.length;
        int cols = grid[0].length;

        // if(row >= rows || row < 0 || col <0 || col >= cols)return;
        
        Changer[] changers = new Changer[] {
            new Changer(0, 1),
            new Changer(0, -1),
            new Changer(1, 0),
            new Changer(-1, 0)
        };

        visited[row][col] = true;
        this.tempVal++;
        for(Changer change: changers){
            int nRow = row + change.row;
            int nCol = col + change.col;
            if(nRow >= rows || nRow < 0 || nCol <0 || nCol >= cols) continue;
            if(visited[nRow][nCol] == false && grid[nRow][nCol]==1){
                dfs(grid, visited,nRow ,nCol);
            }
        }

    }

    public int maxAreaOfIsland(int[][] grid) {
        


        int rows = grid.length;
        int cols = grid[0].length;
        boolean [][] visited = new boolean[rows][cols];

        int ans = 0;
        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                if(visited[i][j] == false && grid[i][j]==1){
                    this.tempVal = 0;
                    dfs(grid, visited, i, j);
                    ans = Math.max(ans, tempVal);
                }
            }
        } 

        return ans;

    }
}
