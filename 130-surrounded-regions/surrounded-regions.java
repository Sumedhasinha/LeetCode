class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int[][] vis = new int[n][m];
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(board[i][j] == 'O'){
                    if(i == 0 || j == 0 || i == n-1 || j == m-1){
                        q.add(new int[]{i , j});
                        vis[i][j] = 1;
                    }
                }
            }
        }
        int[] delrow = {-1 , 0 , +1, 0};
        int [] delcol = {0 , +1 , 0, -1};
        while(!q.isEmpty()){
             
            int [] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            for(int i = 0; i<4; i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];

                if(nrow >= 0 && ncol >= 0 && nrow <n && ncol<m  &&board[nrow][ncol] == 'O' && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    q.add(new int[]{nrow , ncol});
                }

            }

        }

        for(int i =0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(vis[i][j] == 1)continue;
                else{
                    board[i][j] = 'X';
                }
            }
        }
        
        
    }
}