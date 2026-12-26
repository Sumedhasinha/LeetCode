class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
      int n = numCourses;
      ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
      Queue<Integer> q = new LinkedList<>();
      int [] indegree= new int[n];
      int count = 0;

      for (int i = 0; i < n; i++) {
        adj.add(new ArrayList<>());
         }

       for (int[] p : prerequisites) {
        adj.get(p[1]).add(p[0]);
       }

      for(int i = 0; i<n; i++){
        for(int neighbour : adj.get(i)){ 
            indegree[neighbour]++;
        }
      }

        for(int i = 0; i<n; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            count++;
            for(int neighbour : adj.get(node)){
                indegree[neighbour]--;
                if(indegree[neighbour] == 0){
                    q.add(neighbour);
                }
            }
        }

      

      return count == numCourses;

    }
}