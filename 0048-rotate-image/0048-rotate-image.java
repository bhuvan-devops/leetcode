class Solution {
    public void rotate(int[][] matrix) {
        int t=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix[0].length;j++){
                if(i!=j){
                t=matrix[i][j];    
                matrix[i][j]=matrix[j][i];    
                matrix[j][i]=t;    
                }
            }

        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length/2;j++){
               t=matrix[i][matrix[i].length-1-j];
               matrix[i][matrix[i].length-1-j]=matrix[i][j];
               matrix[i][j]=t;
            }
        }
        
    }
}