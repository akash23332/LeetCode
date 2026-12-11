class Solution {
    class pair{
        int row;
        int col;
        pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        Queue<pair> q=new LinkedList<>();
        int m=mat.length;
        int n=mat[0].length;
        int[][] ans=new int[m][n];
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new pair(i,j));
                    ans[i][j]=0;

                } else{
                    ans[i][j]=-1;
                }
            }
        }
        while(!q.isEmpty()){
            pair ele=q.remove();
            int row=ele.row;
            int col=ele.col;
            if(col-1>=0 && ans[row][col-1]==-1){
                ans[row][col-1] =ans[row][col]+1;
                q.add(new pair(row,col-1));
            }

            if(col+1<n && ans[row][col+1]==-1){
                ans[row][col+1] =ans[row][col]+1;
                q.add(new pair(row,col+1));
            }
              if(row+1<m && ans[row+1][col]==-1){
                ans[row+1][col] =ans[row][col]+1;
                q.add(new pair(row+1,col));
            }

            if(row-1>=0 && ans[row-1][col]==-1){
                ans[row-1][col] =ans[row][col]+1;
                q.add(new pair(row-1,col));
            }
        }
        return ans;

        
    }
}