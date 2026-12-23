class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        Character[] visited=new Character[n];
       
        for(int i=0;i<n;i++){
            if(visited[i]==null){
                if(!bfs(i,graph,visited) )return false;

            }
            
            
        }
        return true;
    }
    public boolean bfs(int curr,int[][] graph,Character[] visited){
        int n=graph.length;
        visited[curr]='1';
        Queue<Integer> q=new LinkedList<>();
        q.add(curr);
        while(!q.isEmpty()){
            int front= q.remove();
            int i=(int) front;
            for(int j=0;j<graph[i].length;j++){
                int v=graph[i][j];
                if(visited[v]==null && visited[i]=='1'){
                    visited[v]='2';
                    q.add(v);

                }
                else if(visited[v]==null && visited[i]=='2'){
                    visited[v]='1';
                    q.add(v);

                }
                else if(visited[v]==visited[i]) return false;

            }
            
        }
        return true;
    }
}