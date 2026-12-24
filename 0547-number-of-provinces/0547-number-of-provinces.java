class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int count=0;
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                bfs(i,isConnected,visited);
                count++;


                
            }
        }
        return count;
        
    }
    public void bfs(int i,int[][] isConnected,boolean[] visited){
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        visited[i]=true;
        while(!q.isEmpty()){
            int front=q.remove();
            for(int j=0;j<isConnected[front].length;j++){
                if(isConnected[front][j]==1 && visited[j]==false){
                    q.add(j);
                    visited[j]=true;
                }
            }
        }

    }
}