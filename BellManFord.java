public class BellManFord {
    static int INF = Integer.MAX_VALUE;
    public static void main(String[] args) {

int graph[][] = {
    // 0     1     2     3     4
    {  0,    6,    7,   INF,  INF }, // 0
    { INF,   0,    8,    5,    -4 }, // 1
    { INF, INF,   0,    -3,    9 }, // 2
    { INF,   -2,  INF,   0,   INF }, // 3
    { INF,  INF, INF,    7,     0 }  // 4
};
    findBell(graph,0);
    }
    public static void findBell(int[][] graph,int vertex){
        int n=graph.length;
        int dist[]=new int[n];
        for(int i=0;i<n;i++){
            dist[i]=(i==vertex)?0:INF;
        }
        for(int k=0;k<n-1;k++){
            for(int u=0;u<n;u++){
                if(dist[u]==INF) continue;
                for(int v=0;v<n;v++){
                    if(graph[u][v]!=INF){
                        dist[v]=Math.min(dist[v],dist[u]+graph[u][v]);
                    }
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(graph[i][j]!=INF&&dist[j]>dist[i]+graph[i][j]){
                    System.out.println("Neg Cycle is existed!");
                    return;
                }
            }
        }
        seeResult(dist,vertex);
    }
    public static void seeResult(int[] dist,int vertex){
        int ind=0;
        for(int d:dist){
            System.out.println(vertex+" -> "+ind+" :"+d);
            ind++;
        }
    }
}
