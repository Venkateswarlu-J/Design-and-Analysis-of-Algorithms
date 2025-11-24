public class Hamiltonian{
    public static void main(String args[]){
        int graph[][]={
            {0,1,1,1},
            {1,0,1,0},
            {1,1,0,1},
            {1,0,1,0}
        };
        int N=4;
        int path[]=new int[N];
        path[0]=0;
        boolean visited[]=new boolean[N];
        visited[0]=true;
        findPath(N,0,1,path,visited,graph);
    }
    public static void findPath(int N,int pos,int ind,int[] path,boolean[] visited,int[][] graph){
        if(ind==N&&graph[path[N-1]][0]==1){
            System.out.println("Path::");
            for(int p:path) System.out.print(p+1+" -> ");
            System.out.print(path[0]+1);
            System.out.println();
            return;
        }
        for(int ver=0;ver<N;ver++){
            if(!visited[ver]&&graph[pos][ver]==1){
                if(ver==0) return;
                visited[ver]=true;
                path[ind]=ver;
                findPath(N,ver,ind+1,path,visited,graph);
                visited[ver]=false;
            }
        }
    }
}