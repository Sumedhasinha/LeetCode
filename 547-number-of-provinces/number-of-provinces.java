class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int m = isConnected[0].length;
        int count = 0;
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[n];
        for(int i = 0; i<n; i++){ 
            if(!vis[i]){
                q.add(i);
                vis[i] = true;
                count++;
            }

        while(!q.isEmpty()){ 
          int node = q.poll();

          for(int j = 0; j<m; j++){
            if(isConnected[node][j]== 1 && !vis[j]){
                vis[j] = true;
                q.add(j);
            }
          }

        }
        
        }
        return count ; 
    }

}