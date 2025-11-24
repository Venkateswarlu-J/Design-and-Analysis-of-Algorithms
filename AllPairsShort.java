public class AllPairsShort {
    static int INF=Integer.MAX_VALUE;
    public static void main(String[] args) {
        int mat[][] = {
    // 0    1    2    3
    {  0,   2,   4,  INF }, // 0
    { INF,  0,  -3,  INF }, // 1
    { INF, INF,  0,   2  }, // 2
    { INF,   1, INF,  0  }  // 3
};
        int n=mat.length;
        for(int k=0;k<n;k++){
            for(int row=0;row<n;row++){
                for(int col=0;col<n;col++){
                    if(mat[row][k]==INF||mat[k][col]==INF) continue;
                    if(mat[row][col]>mat[row][k]+mat[k][col]){
                        mat[row][col]=mat[row][k]+mat[k][col];
                    }
                }
            }
        }
        for(int row[]:mat){
            for(int i=0;i<row.length;i++) System.out.print(row[i]+" ");
            System.out.println();
        }
    }
}
