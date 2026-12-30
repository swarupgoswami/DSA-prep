
package graph;

import java.util.*;

public class q1579 {

    static int[] parentAlice;
    static int[] rankAlice;

    static int[] parentBob;
    static int[] rankBob;

    // Find for Alice
    public static int findAlice(int x) {

        if (parentAlice[x] != x) {
            parentAlice[x] = findAlice(parentAlice[x]);
        }

        return parentAlice[x];
    }

    // Find for Bob
    public static int findBob(int x) {

        if (parentBob[x] != x) {
            parentBob[x] = findBob(parentBob[x]);
        }

        return parentBob[x];
    }

    // Union by Rank for Alice
    public static boolean unionAlice(int u, int v) {

        int pu = findAlice(u);
        int pv = findAlice(v);

        if (pu == pv) {
            return false;
        }

        if (rankAlice[pu] < rankAlice[pv]) {

            parentAlice[pu] = pv;

        } else if (rankAlice[pu] > rankAlice[pv]) {

            parentAlice[pv] = pu;

        } else {

            parentAlice[pv] = pu;
            rankAlice[pu]++;
        }

        return true;
    }

    // Union by Rank for Bob
    public static boolean unionBob(int u, int v) {

        int pu = findBob(u);
        int pv = findBob(v);

        if (pu == pv) {
            return false;
        }

        if (rankBob[pu] < rankBob[pv]) {

            parentBob[pu] = pv;

        } else if (rankBob[pu] > rankBob[pv]) {

            parentBob[pv] = pu;

        } else {

            parentBob[pv] = pu;
            rankBob[pu]++;
        }

        return true;
    }

    public static int maxNumEdgesToRemove(int n, int[][] edges) {

        parentAlice = new int[n + 1];
        rankAlice = new int[n + 1];

        parentBob = new int[n + 1];
        rankBob = new int[n + 1];

        // Initialize both DSUs
        for (int i = 1; i <= n; i++) {

            parentAlice[i] = i;
            rankAlice[i] = 0;

            parentBob[i] = i;
            rankBob[i] = 0;
        }

        int usedEdges = 0;

        // STEP 1: Process common edges (Type 3)
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 3) {

                boolean alice = unionAlice(u, v);
                boolean bob = unionBob(u, v);

                // Common edge is useful if it connects
                // components for both Alice and Bob
                if (alice || bob) {
                    usedEdges++;
                }
            }
        }

      
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 1) {

                if (unionAlice(u, v)) {
                    usedEdges++;
                }
            }
        }

       
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 2) {

                if (unionBob(u, v)) {
                    usedEdges++;
                }
            }
        }

       
        int rootAlice = findAlice(1);
        int rootBob = findBob(1);

        for (int i = 2; i <= n; i++) {

            if (findAlice(i) != rootAlice ||
                findBob(i) != rootBob) {

                return -1;
            }
        }

    
        return edges.length - usedEdges;
    }

    public static void main(String[] args) {

        int n = 4;

        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 3},
            {1, 2, 4},
            {1, 1, 2},
            {2, 3, 4}
        };

        int result = maxNumEdgesToRemove(n, edges);

        System.out.println("Maximum removable edges: " + result);
    }
}
