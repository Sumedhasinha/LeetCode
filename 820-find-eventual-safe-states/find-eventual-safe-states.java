  class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] outdegree = new int[n];

        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            rev.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            outdegree[i] = graph[i].length;

            for (int neighbour : graph[i]) {
                rev.get(neighbour).add(i);
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (outdegree[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neighbour : rev.get(node)) {
                outdegree[neighbour]--;

                if (outdegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (outdegree[i] == 0) {
                ans.add(i);
            }
        }

        return ans;
    }
}