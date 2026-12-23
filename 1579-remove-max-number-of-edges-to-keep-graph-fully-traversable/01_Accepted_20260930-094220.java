class DSU {
    int[] parent;

    public DSU(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    public int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        return parent[i] = find(parent[i]); // Path compression
    }

    public boolean union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
            return true;
        }
        return false;
    }
}

class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU Alice = new DSU(n + 1);
        DSU Bob = new DSU(n + 1);
        int total = edges.length;
        int countEdge = 0;
        int comAlice = n;
        int comBob = n;

        // Step 1: Process Type 3 edges first (usable by both Alice and Bob)
        for (int i = 0; i < edges.length; i++) {
            if (edges[i][0] == 3) {
                boolean uAlice = Alice.union(edges[i][1], edges[i][2]);
                boolean uBob = Bob.union(edges[i][1], edges[i][2]);

                if (uAlice) comAlice--;
                if (uBob) comBob--;

                if (uAlice || uBob) {
                    countEdge++;
                }
            }
        }

        // Step 2: Process Type 1 (Alice) and Type 2 (Bob) edges
        for (int i = 0; i < edges.length; i++) {
            if (edges[i][0] == 1) {
                if (Alice.union(edges[i][1], edges[i][2])) {
                    comAlice--;
                    countEdge++;
                }
            } else if (edges[i][0] == 2) {
                if (Bob.union(edges[i][1], edges[i][2])) {
                    comBob--;
                    countEdge++;
                }
            }
        }

        // Step 3: Check if both graphs are fully connected (1 component remaining)
        if (comAlice == 1 && comBob == 1) {
            return total - countEdge;
        }

        return -1;
    }
}