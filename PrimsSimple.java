import java.util.*;

public class PrimsSimple {

    public static void main(String[] args) {

        int INF = 999;
        int cost[][] = {
                {INF, 4,   6,   INF, INF},
                {4,   INF, 6,   3,   INF},
                {6,   6,   INF, 1,   5},
                {INF, 3,   1,   INF, 2},
                {INF, INF, 5,   2,   INF}
        };

        prim(cost, 5);
    }

    public static void prim(int[][] cost, int n) {

        int[] near = new int[n];        // stores nearest included vertex
        int[][] t = new int[2][n - 1];  // store MST edges
        int INF = 999999;

        // Step - find minimum edge to start
        int min = INF;
        int u = -1, v = -1;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (cost[i][j] < min) {
                    min = cost[i][j];
                    u = i;
                    v = j;
                }
            }
        }

        t[0][0] = u; // first edge
        t[1][0] = v;

        // Mark u and v as included in MST
        for (int i = 0; i < n; i++) {
            if (cost[i][u] < cost[i][v])
                near[i] = u;
            else
                near[i] = v;
        }

        near[u] = near[v] = -1; // included in MST

        // Add remaining n-2 edges
        for (int i = 1; i < n - 1; i++) {
            int k = -1;
            min = INF;

            // find vertex with minimum cost edge among near[]
            for (int j = 0; j < n; j++) {
                if (near[j] != -1 && cost[j][near[j]] < min) {
                    k = j;
                    min = cost[j][near[j]];
                }
            }

            // add edge to MST
            t[0][i] = k;
            t[1][i] = near[k];
            near[k] = -1;

            // update near array
            for (int j = 0; j < n; j++) {
                if (near[j] != -1 && cost[j][k] < cost[j][near[j]]) {
                    near[j] = k;
                }
            }
        }

        // Print MST
        System.out.println("Edges in MST:");
        int totalCost = 0;
        for (int i = 0; i < n - 1; i++) {
            System.out.println(t[0][i] + " - " + t[1][i] + " (cost=" + cost[t[0][i]][t[1][i]] + ")");
            totalCost += cost[t[0][i]][t[1][i]];
        }

        System.out.println("Total Minimum Cost = " + totalCost);
    }
}