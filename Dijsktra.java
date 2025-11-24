public class Dijsktra {
    static int INF = Integer.MAX_VALUE;
    public static void main(String[] args) {

    int graph[][] = {
        //A    B    C    D    E
        {  0,   2,  INF,  1,  INF }, // A
        {  2,   0,    3,  2,  INF }, // B
        {INF,   3,    0, INF,   4 }, // C
        {  1,   2,  INF,   0,   5 }, // D
        {INF, INF,    4,   5,   0 }  // E
    };
    findDisjktras(graph,0);
    }
    public static void findDisjktras(int[][] graph,int vertex){
        int n=graph.length;
        int dist[]=new int[n];
        boolean[] seen=new boolean[n];
        for(int i=0;i<n;i++){
            if(vertex==i) dist[i]=0;
            else dist[i]=graph[vertex][i];
        }
        seen[vertex]=true;
        for(int v=0;v<n;v++){
            int u=findMin(dist,seen);
            if(u==-1){
                seeResult(dist,vertex);
                break;
            }
            seen[u]=true;
            for(int i=0;i<n;i++){
                if(!seen[i]&&graph[u][i]!=INF&&dist[i]>dist[u]+graph[u][i]) dist[i]=dist[u]+graph[u][i];
            }
        }
    }
    public static void seeResult(int[] dist,int vertex){
        int ind=0;
        for(int d:dist){
            System.out.println(vertex+" -> "+ind+" :"+d);
            ind++;
        }
    }
    public static int findMin(int[] dist,boolean[] seen){
        int min=INF,ind=-1;
        for(int i=0;i<dist.length;i++) if(!seen[i]&&min>dist[i]){
            min=dist[i];
            ind=i;
        }
        System.out.println(ind);
        return ind;
    }
}
