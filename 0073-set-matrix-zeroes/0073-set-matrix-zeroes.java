class Solution {
    class Double{
        int first;
        int second;
        Double(int first,int second){
            this.first=first;
            this.second=second;
        }
    }
    public void replace(int[][] matrix,int i,int j){
        for(int k=0;k<matrix.length;k++){
            matrix[k][j]=0;
        }
        for(int k=0;k<matrix[0].length;k++){
            matrix[i][k]=0;
        }

    }
    public void setZeroes(int[][] matrix) {
        ArrayList<Double> ans=new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    ans.add(new Double(i,j));
                }
            }
        }
        for(int l=0;l<ans.size();l++){
            Double ele=ans.get(l);
            int i=ele.first;
            int j=ele.second;
            replace(matrix,i,j);

        }

        
    }
}