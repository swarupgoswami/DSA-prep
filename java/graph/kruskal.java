
package graph;

import java.util.*;

public class kruskal {

    static class Edge {
        int src, dest, wt;

        Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    static int find(int node, ArrayList<Integer> parent) {
        if (parent.get(node) == node) {
            return node;
        }

        int ultimateParent = find(parent.get(node), parent);
        parent.set(node, ultimateParent);

        return ultimateParent;
    }

    static void union(int u, int v,
                      ArrayList<Integer> parent,
                      ArrayList<Integer> rank) {

        int pu = find(u, parent);
        int pv = find(v, parent);

        if (rank.get(pu) < rank.get(pv)) {
            parent.set(pu, pv);
        }
        else if (rank.get(pu) > rank.get(pv)) {
            parent.set(pv, pu);
        }
        else {
            parent.set(pv, pu);
            rank.set(pu, rank.get(pu) + 1);
        }
    }

    static void kruskal(int V, ArrayList<Edge> edges) {

        Collections.sort(edges, (a, b) -> a.wt - b.wt);

        ArrayList<Integer> parent = new ArrayList<>();
        ArrayList<Integer> rank = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            parent.add(i);
            rank.add(0);
        }

        int mstWeight = 0;
        int count = 0;

        for (Edge e : edges) {

            int pu = find(e.src, parent);
            int pv = find(e.dest, parent);

            if (pu != pv) {

                union(pu, pv, parent, rank);

                mstWeight += e.wt;
                count++;

                System.out.println(e.src + " - " + e.dest
                                   + " : " + e.wt);

                if (count == V - 1) {
                    break;
                }
            }
        }

        System.out.println("MST Weight: " + mstWeight);
    }

    public static void main(String[] args) {

        int V = 4;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        kruskal(V, edges);
    }
}
