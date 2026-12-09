
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        if (grid[0][0] == 1 || grid[n-1][m-1] == 1)
            return -1;

        if (n == 1 && m == 1) return 1;

        Queue<int[]> q = new LinkedList<>();

        int[][] vis = new int[n][m];

        q.offer(new int[]{0, 0});
        vis[0][0] = 1;

        int steps = 1;

        int[] delr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] delc = {-1, 0, 1, -1, 1, -1, 0, 1};

        while (!q.isEmpty()) {

            int size = q.size();

            while (size-- > 0) {

                int[] cell = q.poll();

                int row = cell[0];
                int col = cell[1];

                for (int i = 0; i < 8; i++) {

                    int nrow = row + delr[i];
                    int ncol = col + delc[i];

                    if (nrow >= 0 && nrow < n &&
                        ncol >= 0 && ncol < m &&
                        vis[nrow][ncol] == 0 &&
                        grid[nrow][ncol] == 0) {

                        if (nrow == n-1 && ncol == m-1)
                            return steps + 1;

                        q.offer(new int[]{nrow, ncol});
                        vis[nrow][ncol] = 1;
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}
