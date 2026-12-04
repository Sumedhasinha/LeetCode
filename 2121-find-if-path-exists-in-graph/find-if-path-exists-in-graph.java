class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source == destination)return true;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        boolean [] vis = new boolean[n];
        for(int i = 0; i<n; i++){
            adj.add(new ArrayList<>());
         
        }

        for(int [] edge : edges){
            int u = edge[0];
            int v= edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        vis[source] = true;
        while(!q.isEmpty()){
            int node = q.poll();

            for(int neighbour : adj.get(node)){
                if(!vis[neighbour]){ 
                if(neighbour == destination) return true;
                else{
                    q.add(neighbour);
                    vis[neighbour] = true;
                }
                }
            }

            
        }

        return false;
        
    }
}