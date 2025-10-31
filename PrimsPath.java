import java.util.Arrays;

public class PrimsPath {
    static int V=5;//no of vertices
    public static void main(String[] args) {
        int mat[][]={
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };
        fidnThePath(mat);
    }
    public static void fidnThePath(int[][] mat){
        int key[]=new int[V];
        int parent[]=new int[V];
        boolean visit[]=new boolean[V];
        Arrays.fill(key,Integer.MAX_VALUE);
        key[0]=0;
        parent[0]=-1;
        for(int i=0;i<V;i++){
            int u=findMinVer(key,visit);
            visit[u]=true;
            for(int v=0;v<V;v++){
                if(!visit[v]&&mat[u][v]!=0&&mat[u][v]<key[v]){
                    key[v]=mat[u][v];
                    parent[v]=u;
                }
            }
        }
        int res=0;
        for(int val:key) res+=val;
        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " : " + mat[i][parent[i]]);
        }
        System.out.println(res);

    }
    public static int findMinVer(int[] key,boolean[] visit){
        int res=Integer.MAX_VALUE,min=0;
        for(int i=0;i<V;i++){
            if(!visit[i]&key[i]<res){
                min=i;
                res=key[i];
            }
        }
        return min;
    }
}
