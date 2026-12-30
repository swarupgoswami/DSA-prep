
package graph;

import java.util.*;

public class q1584 {

    public static int minCostConnectPoints(int[][] points) {

        int n = points.length;

        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

    
        boolean[] visited = new boolean[n];

     
        pq.add(new int[]{0, 0});

        int totalCost = 0;
        int count = 0;

        while (!pq.isEmpty() && count < n) {

            int[] curr = pq.poll();

            int cost = curr[0];
            int node = curr[1];


            if (visited[node]) {
                continue;
            }

           
            visited[node] = true;

            totalCost += cost;
            count++;

    
            for (int next = 0; next < n; next++) {

                if (!visited[next]) {

                    
                    int distance =
                        Math.abs(points[node][0] - points[next][0])
                        +
                        Math.abs(points[node][1] - points[next][1]);

                    pq.add(new int[]{distance, next});
                }
            }
        }

        return totalCost;
    }

    public static void main(String[] args) {

        int[][] points = {
            {0, 0},
            {2, 2},
            {3, 10},
            {5, 2},
            {7, 0}
        };

        int result = minCostConnectPoints(points);

        System.out.println("Minimum Cost: " + result);
    }
}
