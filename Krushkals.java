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
        List<Edge> edges=new ArrayList<>();
        edges.add(new Edge(0, 1, 2));
        edges.add(new Edge(0, 3, 6));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 8));
        edges.add(new Edge(1, 4, 5));
        edges.add(new Edge(2, 4, 7));
        edges.add(new Edge(3, 4, 9));
        findPath(edges);
    }
    public static void findPath(List<Edge> edges){
        Collections.sort(edges);
        int parent[]=new int[5];
        int minCost=0;
        for(int i=0;i<5;i++) parent[i]=i;
        int eCount=0;
        for(Edge edge:edges){
            int srcP=find(edge.src,parent);
            int destP=find(edge.dest,parent);
            if(srcP!=destP){
                union(srcP,destP,parent);
                minCost+=edge.weight;
                eCount++;

            }
            if(eCount==4) break;
        }
        System.out.println(minCost);
    }
    public static int find(int v,int[] parent){
        if(parent[v]!=v){
            parent[v]=find(parent[v],parent);
        }
        return parent[v];
    }
    public static void union(int a,int b,int[] parent){
        parent[find(a,parent)]=find(b,parent);
    }
}
