class Solution {
    class pair{
        int row;
        int col;
        pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visit=new boolean[m][n];
        int maxCount=0;
        for(int i=0; i<m;i++){
            for(int j=0;j<n;j++){
                if(visit[i][j]==false && grid[i][j]==1){
                   int area= bfs(i,j,grid,visit);
                   maxCount=Math.max(area,maxCount);
                }
            }
        }
        return maxCount;
        
    }
    public int bfs(int i,int j,int[][] grid,boolean[][] visit){
        int m=grid.length;
        int n=grid[0].length;
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(i,j));
        visit[i][j]=true;
        int count=0;
         while(!q.isEmpty()){
            
            pair front=q.remove();
            int row=front.row;
            int col=front.col;
            if(col+1<n && grid[row][col+1]==1 && visit[row][col+1]==false){
                q.add(new pair(row,col+1));
                visit[row][col+1]=true;

            }
            if(col-1>=0 && grid[row][col-1]==1 && visit[row][col-1]==false){
                q.add(new pair(row,col-1));
                visit[row][col-1]=true;

            }
            if(row+1<m && grid[row+1][col]==1 && visit[row+1][col]==false){
                q.add(new pair(row+1,col));
                visit[row+1][col]=true;

            }
             if(row-1>=0 && grid[row-1][col]==1 && visit[row-1][col]==false){
                q.add(new pair(row-1,col));
                visit[row-1][col]=true;

            }
            count++;
            
        }
        return count;
       
        
    }
}