class Solution {
    int[] parent;

    public int minScore(int n, int[][] roads) {
        parent = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
        for (int[] r : roads) {
            union(r[0], r[1]);
        }
        int minScore = Integer.MAX_VALUE;
        int root1 = find(1);
        for (int[] r : roads) {
            if (find(r[0]) == root1) {
                minScore = Math.min(minScore, r[2]);
            }
        }
        return minScore;
    }
    private int find(int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent[i]); 
    }
    private void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) parent[rootI] = rootJ;
    }
}