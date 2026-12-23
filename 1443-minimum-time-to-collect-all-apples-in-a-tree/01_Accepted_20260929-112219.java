import java.util.*;

class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges)
         { adj.get(e[0]).add(e[1]);
          adj.get(e[1]).add(e[0]); }
        return dfs(0, -1, adj, hasApple);
    }

    private int dfs(int curr, int parent, List<List<Integer>> adj, List<Boolean> hasApple) {
        int time = 0;
        for (int child : adj.get(curr)) {
            if (child == parent) continue;
            int childTime = dfs(child, curr, adj, hasApple);
            if (childTime > 0 || hasApple.get(child)) time += childTime + 2;
        }
        return time;
    }
}