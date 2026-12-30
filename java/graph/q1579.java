
package graph;

public class q1579 {

    static int[] parentAlice;
    static int[] aliceHeight;

    static int[] parentBob;
    static int[] bobHeight;


    public static int findAlice(int x) {

        if (parentAlice[x] != x) {
            parentAlice[x] = findAlice(parentAlice[x]);
        }

        return parentAlice[x];
    }

    public static int findBob(int x) {

        if (parentBob[x] != x) {
            parentBob[x] = findBob(parentBob[x]);
        }

        return parentBob[x];
    }


    public static boolean unionAlice(int u, int v) {

        int pu = findAlice(u);
        int pv = findAlice(v);

        if (pu == pv) {
            return false;
        }

        if (aliceHeight[pu] < aliceHeight[pv]) {

            parentAlice[pu] = pv;

        } else if (aliceHeight[pu] > aliceHeight[pv]) {

            parentAlice[pv] = pu;

        } else {

            parentAlice[pv] = pu;
            aliceHeight[pu]++;
        }

        return true;
    }

 
    public static boolean unionBob(int u, int v) {

        int pu = findBob(u);
        int pv = findBob(v);

        if (pu == pv) {
            return false;
        }

        if (bobHeight[pu] < bobHeight[pv]) {

            parentBob[pu] = pv;

        } else if (bobHeight[pu] > bobHeight[pv]) {

            parentBob[pv] = pu;

        } else {

            parentBob[pv] = pu;
            bobHeight[pu]++;
        }

        return true;
    }

    public static int maxNumEdgesToRemove(int n, int[][] edges) {

        parentAlice = new int[n + 1];
        aliceHeight = new int[n + 1];

        parentBob = new int[n + 1];
        bobHeight = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            parentAlice[i] = i;
            aliceHeight[i] = 0;

            parentBob[i] = i;
            bobHeight[i] = 0;
        }

        int usedEdges = 0;

        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 3) {

                boolean alice = unionAlice(u, v);
                boolean bob = unionBob(u, v);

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

        int ans = maxNumEdgesToRemove(n, edges);

        System.out.println("Maximum removable edges: " + ans);
    }
}
