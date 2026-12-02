class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        int maxcount = 0;
        int currcount = 1;
        Queue<int []> q = new LinkedList<>();
        int [][]vis = new int[n][m];

        int[] delrow = { +1, 0, -1, 0};
        int[] delcol = {0 , +1, 0, -1};

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 1 && vis[i][j] == 0){
                    q.add(new int[]{i , j});
                    vis[i][j] = 1;
                    currcount = 1;

                    while(!q.isEmpty()){
                        int [] cells = q.poll();
                        int row = cells[0];
                        int col = cells[1];

                        for(int a = 0 ; a<4 ; a++){
                            int nrow = row + delrow[a];
                            int ncol = col + delcol[a];

                            if( nrow >= 0 && nrow <n && ncol >= 0 && ncol <m && vis[nrow][ncol]== 0 && grid[nrow][ncol]== 1){
                                q.add(new int[]{nrow , ncol});
                                vis[nrow][ncol] = 1;
                                currcount++;
                            }
                             
                        }
                    }
                   maxcount = Math.max(maxcount , currcount);
                }
                }

            }
        
        return maxcount;
        
    }
}