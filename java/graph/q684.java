
package graph;

public class q684 {

    static int[] parent;
    static int[] height;

    
    public static int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

   
    public static boolean union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

      
        if (pu == pv) {
            return false;
        }

        if (height[pu] < height[pv]) {

            parent[pu] = pv;

        } else if (height[pu] > height[pv]) {

            parent[pv] = pu;

        } else {

            parent[pv] = pu;
            height[pu]++;
        }

        return true;
    }

    public static void main(String[] args) {

       
        int[][] edges = {
            {1, 2},
            {1, 3},
            {2, 3}
        };

        int n = 3;

        parent = new int[n + 1];
        height = new int[n + 1];


        for (int i = 1; i <= n; i++) {

            parent[i] = i;
            height[i] = 0;
        }

      
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (!union(u, v)) {

                System.out.println(
                    "Redundant Edge: [" + u + ", " + v + "]"
                );

                break;
            }
        }
    }
}
