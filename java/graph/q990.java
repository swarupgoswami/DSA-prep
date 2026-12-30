
package graph;

public class q990 {

    static int[] parent;
    static int[] rank;

   
    public static int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public static void union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return;
        }

        if (rank[pu] < rank[pv]) {

            parent[pu] = pv;

        } 
        else if (rank[pu] > rank[pv]) {

            parent[pv] = pu;

        } 
        else {

            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public static boolean equationsPossible(String[] equations) {

        parent = new int[26];
        rank = new int[26];

       
        for (int i = 0; i < 26; i++) {

            parent[i] = i;
            rank[i] = 0;
        }

        
        for (String equation : equations) {

            if (equation.charAt(1) == '=') {

                int u = equation.charAt(0) - 'a';
                int v = equation.charAt(3) - 'a';

                union(u, v);
            }
        }

    
        for (String equation : equations) {

            if (equation.charAt(1) == '!') {

                int u = equation.charAt(0) - 'a';
                int v = equation.charAt(3) - 'a';

                
                if (find(u) == find(v)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String[] equations = {
            "a==b",
            "b==c",
            "a==c"
        };

        boolean result = equationsPossible(equations);

        System.out.println(result);
    }
}
