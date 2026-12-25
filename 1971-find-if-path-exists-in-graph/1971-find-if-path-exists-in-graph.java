class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

       
       boolean[] visited=new boolean[n];
       
       return dfs(source,destination,visited,adj);
    
    }
    public boolean dfs(int node, int destination, boolean[] visited,ArrayList<ArrayList<Integer>> adj){
        if(node == destination) return true;
        visited[node]=true;
        for(int ele:adj.get(node)){
            if(!visited[ele]){
                if(dfs(ele,destination,visited,adj))
                return true;
            }
        }
        return false;
    }
}