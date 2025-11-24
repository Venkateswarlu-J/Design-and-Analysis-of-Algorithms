import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Edge implements Comparable<Edge>{
    int src,dest,weight;
    Edge(int src,int dest,int weight){
        this.src=src;
        this.dest=dest;
        this.weight=weight;
    }
    public int compareTo(Edge other){
        return this.weight-other.weight;
    }
}
public class Krushkals {
    public static void main(String[] args) {
        List<Edge> edges = new ArrayList<>(); 
        edges.add(new Edge(0, 1, 2)); 
        edges.add(new Edge(0, 3, 6)); 
        edges.add(new Edge(1, 2, 3)); 
        edges.add(new Edge(1, 3, 8)); 
        edges.add(new Edge(1, 4, 5)); 
        edges.add(new Edge(2, 4, 7)); 
        edges.add(new Edge(3, 4, 9));
        findKrushkal(edges,5);
    }
    public static void findKrushkal(List<Edge> edges,int vertex){
        Collections.sort(edges);
        int parent[]=new int[vertex];
        for(int i=0;i<vertex;i++) parent[i]=i;
        int min=0,edg=0;
        for(Edge edge:edges){
            int srp=find(edge.src,parent);
            int destp=find(edge.dest,parent);
            if(srp!=destp){
                union(srp,destp,parent);
                min+=edge.weight;
                edg++;
            }
            if(edg==vertex-1) break;
        }
        System.out.println("MIn Cost::"+min);
    }
    public static int find(int v,int[] parent){
        if(parent[v]!=v) parent[v]=find(parent[v],parent);
        return parent[v];
    }
    public static void union(int src,int dest,int[] parent){
        int s=find(src,parent);
        int d=find(dest,parent);
        parent[s]=d;
    }
}
