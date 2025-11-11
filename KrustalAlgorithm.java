// L00170935 - Cashel Mc Daid
// References:
// https://www.geeksforgeeks.org/dsa/kruskals-minimum-spanning-tree-algorithm-greedy-algo-2/

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class GfG {
    public static int kruskalsMST(int V, int[][] edges) {

        // Sort all edges based on weight
        Arrays.sort(edges, Comparator.comparingInt(e -> e[2]));

        // Traverse edges in sorted order
        DSU dsu = new DSU(V);
        int cost = 0, count = 0;

        for (int[] e : edges) {
            int x = e[0], y = e[1], w = e[2];

            // Make sure that there is no cycle
            if (dsu.find(x) != dsu.find(y)) {
                dsu.union(x, y);
                cost += w;
                if (++count == V - 1) break;
            }
        }
        return cost;
    }

    public static void main(String[] args) {

        // An edge contains, weight, source and destination
        int[][] edges = {
            {0, 1, 10}, {1, 3, 15}, {2, 3, 4}, {2, 0, 6}, {0, 3, 5}
        };

        System.out.println(kruskalsMST(4, edges));

        // USER INPUT 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numbers separated by spaces: ");

        String line = sc.nextLine().trim();
        if (line.isEmpty()) return;

        String[] parts = line.split("\\s+");
        int n = parts.length;

        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = Integer.parseInt(parts[i]);

        // Build complete graph edges: 
        int totalEdges = n * (n - 1) / 2;
        int[][] userEdges = new int[totalEdges][3];

        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                userEdges[idx][0] = i;
                userEdges[idx][1] = j;
                userEdges[idx][2] = Math.abs(values[i] - values[j]);
                idx++;
            }
        }

        // Find MST edges separately (to print them)
        DSU dsu = new DSU(n);
        Arrays.sort(userEdges, Comparator.comparingInt(e -> e[2]));

        System.out.println("Following are the edges in the constructed MST");

        int totalCost = 0;
        int count = 0;

        for (int[] e : userEdges) {
            int u = e[0], v = e[1], w = e[2];

            if (dsu.find(u) != dsu.find(v)) {
                dsu.union(u, v);
                totalCost += w;
                count++;

                System.out.println(values[u] + " -- " + values[v] + " == " + w);

                if (count == n - 1) break;
            }
        }

        System.out.println("Minimum Cost Spanning Tree: " + totalCost);
    }
}

// Disjoint set data structure
class DSU {
    private int[] parent, rank;

    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    public int find(int i) {
        if (parent[i] != i) parent[i] = find(parent[i]);
        return parent[i];
    }

    public void union(int x, int y) {
        int s1 = find(x), s2 = find(y);
        if (s1 != s2) {
            if (rank[s1] < rank[s2]) parent[s1] = s2;
            else if (rank[s1] > rank[s2]) parent[s2] = s1;
            else {
                parent[s2] = s1;
                rank[s1]++;
            }
        }
    }
}
