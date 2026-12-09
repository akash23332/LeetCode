class Solution {
    class pair{
        int row;
        int col;
        pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    
    public int numEnclaves(int[][] grid) {
        Queue<pair> q=new LinkedList<>();
       for(int i=0;i<grid[0].length;i++){
        if(grid[0][i]==1){
            grid[0][i]=-1;
            q.add(new pair(0,i));

        }
        if(grid[grid.length-1][i]==1){
            grid[grid.length-1][i]=-1;
            q.add(new pair(grid.length-1,i));
        }
       }
       for(int i=0;i<grid.length;i++){
        if(grid[i][0]==1){
            grid[i][0]=-1;
            q.add(new pair(i,0));

        }
        if(grid[i][grid[0].length-1]==1){
            grid[i][grid[0].length-1]=-1;
            q.add(new pair(i,grid[0].length-1));
        }
       }
       while(!q.isEmpty()){
        pair val=q.remove();
        int row=val.row;
        int col=val.col;
        if(col-1>=0 && grid[row][col-1]==1){
            grid[row][col-1]=-1;
            q.add(new pair(row,col-1));
        }
        if(col+1<grid[0].length && grid[row][col+1]==1){
            grid[row][col+1]=-1;
            q.add(new pair(row,col+1));
        }
        if(row-1>=0 && grid[row-1][col]==1){
            grid[row-1][col]=-1;
            q.add(new pair(row-1,col));
        }
        if(row+1<grid.length && grid[row+1][col]==1){
            grid[row+1][col]=-1;
            q.add(new pair(row+1,col));
        }
       }
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1 ){
                   count++;
                }

            }
        }
        return count;
        
        
    }
}