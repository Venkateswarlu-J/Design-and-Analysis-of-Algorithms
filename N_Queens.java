public class N_Queens {
    public static void main(String args[]){
        int n=4;
        if((n&(n-1))!=0){
            System.out.println("Not valid input give in 2 power ");
            return;
        }
        int res[]=new int[n];
        findNQueens(n,res,0);
    }
    public static void findNQueens(int n,int[] res,int pos){
        if(pos==n){
            printRes(res);
            return;
        }
        for(int i=0;i<n;i++){
            if(isPlace(res,i,pos)){
                res[pos]=i;
                findNQueens(n, res, pos+1);
            }
        }

    }
    public static boolean isPlace(int[] res,int col,int pos){
        for(int ind=0;ind<pos;ind++){
            if(res[ind]==col) return false;
        }
        for(int ind=0;ind<pos;ind++){
            if(Math.abs(res[ind]-col)==Math.abs(ind-pos)) return false;
        }
        return true;
    }
    public static void printRes(int[] res){
        System.out.println();
        for(int pos:res){
            for(int ind=0;ind<res.length;ind++){
                if(ind==pos) System.out.print("Q |");
                else System.out.print(".| ");
            }    
            System.out.println();
        }
    }
}
