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

        Queue<Integer> q=new LinkedList<>();
        boolean[] visited=new boolean[n];
        q.add(source);
        visited[source]=true;
        while(!q.isEmpty()){
            int val=q.remove();
            if(val==destination) return true;
            for(int ele:adj.get(val)){
            if(!visited[ele]){
                visited[ele]=true;
                q.add(ele);
            }
            }
        }
        return false;

    }
}