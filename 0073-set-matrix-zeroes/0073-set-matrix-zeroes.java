class Solution {
    public void setZeroes(int[][] matrix) {
        int n =matrix.length;
        int m =matrix[0].length;
        
        //pointings
        //boolean [] colms=new boolean[n] 
        // int [] rows =new int[n];
        // int [] cols =new int[m];
         
        //  for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         if(matrix[i][j]==0){
        //             rows[i]=1;
        //             cols[j]=1;
        //         }
        //     }
        //  }
        
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         if(rows[i]==1 || cols[j]==1 ){
        //             matrix[i][j]=0;
        //         }
        //     }
        // }

    boolean firstrow=false;
    boolean firstcolumn=false;
    for(int i=0;i<n;i++){
        if (matrix[i][0]==0){
         firstrow=true;
        }
    }

    for(int j=0;j<m;j++){
        if(matrix[0][j]==0){
            firstcolumn=true;
        }
    }

   for(int i=1;i<n;i++){
    for(int j=1;j<m;j++){
        if(matrix[i][j]==0){
            matrix[i][0]=0;
            matrix[0][j]=0;
        }
    }
   }
   
   //using markers

   for(int i=1;i<n;i++){
    for(int j=1;j<m;j++){
        if(matrix[i][0]==0 || matrix[0][j]==0){
            matrix[i][j]=0;
        }
    }
   }
   if(firstrow){
    for(int i=0;i<n;i++){
      matrix[i][0]=0;
    }}
       if(firstcolumn){
    for(int i=0;i<m;i++){
      matrix[0][i]=0;
    }
   }
    
}}