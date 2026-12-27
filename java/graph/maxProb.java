
package graph;

import java.util.*;

public class maxProb {

    static class Pair {
        int node;
        double prob;

        Pair(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }

    public double max_Prob(int n, int[][] edges, double[] succprob,
                          int start, int end) {

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            double prob = succprob[i];

            adj.get(u).add(new Pair(v, prob));
            adj.get(v).add(new Pair(u, prob));
        }

        // Maximum probability for each node
        double[] dist = new double[n];

        Arrays.fill(dist, 0.0);

        dist[start] = 1.0;

        // Max Heap: highest probability comes first
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b.prob, a.prob)
        );

        pq.add(new Pair(start, 1.0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int u = curr.node;
            double d = curr.prob;

            // Skip outdated entries
            if (d < dist[u]) {
                continue;
            }

            // Destination reached
            if (u == end) {
                return d;
            }

            // Traverse neighbours
            for (Pair it : adj.get(u)) {

                int v = it.node;
                double wt = it.prob;

                double newProb = d * wt;

                if (newProb > dist[v]) {

                    dist[v] = newProb;

                    pq.add(new Pair(v, newProb));
                }
            }
        }

        return dist[end];
    }

    public static void main(String[] args) {

        maxProb obj = new maxProb();

        int n = 3;

        int[][] edges = {
            {0, 1},
            {1, 2},
            {0, 2}
        };

        double[] succprob = {
            0.5, 0.5, 0.2
        };

        int start = 0;
        int end = 2;

        System.out.println(
            obj.max_Prob(n, edges, succprob, start, end)
        );
    }
}
