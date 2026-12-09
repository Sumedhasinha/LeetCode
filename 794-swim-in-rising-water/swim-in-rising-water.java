class Solution {
    public int swimInWater(int[][] grid) {
        PriorityQueue< int[]> q = new PriorityQueue<>((a,b)->Integer.compare(a[2], b[2]));
        int n = grid.length;

        int[][]dist = new int[n][n];
        for (int[] row : dist) {
         Arrays.fill(row, Integer.MAX_VALUE);
         }

        q.add(new int[]{0 , 0 , grid[0][0]});
        dist[0][0] = grid[0][0];
        

        int [] delrow = { +1 , -1, 0, 0};
        int[] delcol = {0 , 0 , +1, -1};

        while(!q.isEmpty()){
            int[] cells = q.poll();
            int row = cells[0];
            int col = cells[1];
            int currtime = cells[2];

            for(int i = 0; i<4; i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];

    if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < n){
        int newtime = Math.max(currtime, grid[nrow][ncol]);
        if (newtime < dist[nrow][ncol]) {
           dist[nrow][ncol] = newtime;
           q.offer(new int[]{nrow, ncol, newtime});
        }
        
         }
            }
        }

        
        return dist[n-1][n-1];
        
    }
}