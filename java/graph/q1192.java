
package graph;

import java.util.*;

public class q1192 {

    static ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

    static int[] dt;
    static int[] earliest;

    static int timer = 1;

    public static void trajan(int node, int parent) {

        dt[node] = earliest[node] = timer++;

        for (int it : adj.get(node)) {

            if (it == parent) continue;

            if (dt[it] == -1) {

                trajan(it, node);

                earliest[node] = Math.min(
                    earliest[node], earliest[it]
                );

                
                if (earliest[it] > dt[node]) {
                    System.out.println(node + " - " + it);
                }

            } else {

                earliest[node] = Math.min(
                    earliest[node], dt[it]
                );
            }
        }
    }

    public static void main(String[] args) {

        int n = 4;

       
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

       
        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(1).add(2);
        adj.get(2).add(1);

        adj.get(2).add(0);
        adj.get(0).add(2);

        adj.get(1).add(3);
        adj.get(3).add(1);

        dt = new int[n];
        earliest = new int[n];

        Arrays.fill(dt, -1);
        Arrays.fill(earliest, -1);

     
        for (int i = 0; i < n; i++) {
            if (dt[i] == -1) {
                trajan(i, -1);
            }
        }
    }
}
