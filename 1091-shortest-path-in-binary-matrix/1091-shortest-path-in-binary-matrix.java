class Solution {
    class pair{
        int row;
        int col;
        pair(int row, int col){
            this.row=row;
            this.col=col;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visit=new boolean[m][n];
        Queue<pair> q=new LinkedList<>();
        if(grid[0][0]==1 || grid[m-1][n-1]==1) return -1;
        int count=1;
        q.add(new pair(0,0));
        visit[0][0]=true;
        while(!q.isEmpty()){
              int size = q.size();

            for(int i = 0; i < size; i++) {

                pair front = q.remove();

                int row = front.row;
                int col = front.col;

                if(row == m-1 && col == n-1) {
                    return count;
                }
            if(col+1<n && grid[row][col+1]==0 && visit[row][col+1]==false){
                q.add(new pair(row,col+1));
                visit[row][col+1]=true;

            }
            if(col-1>=0 && grid[row][col-1]==0 && visit[row][col-1]==false){
                q.add(new pair(row,col-1));
                visit[row][col-1]=true;

            }
            if(row+1<m && grid[row+1][col]==0 && visit[row+1][col]==false){
                q.add(new pair(row+1,col));
                visit[row+1][col]=true;

            }
            if(row-1>=0 && grid[row-1][col]==0 && visit[row-1][col]==false){
                q.add(new pair(row-1,col));
                visit[row-1][col]=true;

            }
            if(row-1>=0 && col-1>=0 && grid[row-1][col-1]==0 && visit[row-1][col-1]==false ){
                q.add(new pair(row-1,col-1));
                visit[row-1][col-1]=true;

            }
            if(row+1<m && col-1>=0 && grid[row+1][col-1]==0 && visit[row+1][col-1]==false ){
                q.add(new pair(row+1,col-1));
                visit[row+1][col-1]=true;

            }
            if(row-1>=0 && col+1<n && grid[row-1][col+1]==0 && visit[row-1][col+1]==false ){
                q.add(new pair(row-1,col+1));
                visit[row-1][col+1]=true;

            }
            if(row+1<m && col+1<n && grid[row+1][col+1]==0 && visit[row+1][col+1]==false ){
                q.add(new pair(row+1,col+1));
                visit[row+1][col+1]=true;

            }}

            count++;

        }
        return -1;


       
                
        
        
        
    }
}