class Solution {

    public class pair {
        int vertex;
        int parent;

        pair(int vertex, int parent) {
            this.vertex = vertex;
            this.parent = parent;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            boolean[] visited = new boolean[n + 1];

            if(bfs(u, v, visited, adj)) {
                return new int[]{u, v};
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[]{};
    }

    public boolean bfs(int src, int dest, boolean[] visited,
                       ArrayList<ArrayList<Integer>> adj) {

        Queue<pair> q = new LinkedList<>();

        visited[src] = true;
        q.add(new pair(src, -1));

        while(!q.isEmpty()) {

            pair ele = q.remove();

            int vertex = ele.vertex;
            int parent = ele.parent;

            if(vertex == dest) {
                return true;
            }

            for(int i : adj.get(vertex)) {

                if(!visited[i]) {

                    visited[i] = true;
                    q.add(new pair(i, vertex));

                }
                else if(i != parent) {
                    return true;
                }
            }
        }

        return false;
    }
}