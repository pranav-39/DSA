import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    public boolean canFinish(int num, int[][] pre) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] deg = new int[num];
        for (int i = 0; i < num; i++) adj.add(new ArrayList<>());
        for (int[] edge : pre) {
            adj.get(edge[1]).add(edge[0]);
            deg[edge[0]]++;
        }
        Queue<Integer> que = new LinkedList<>();
        for (int i = 0; i < num; i++) {
            if (deg[i] == 0) que.add(i);
        }
        int cnt = 0;
        while (!que.isEmpty()) {
            int cur = que.poll();
            cnt++;
            for (int nxt : adj.get(cur)) {
                if (--deg[nxt] == 0) que.add(nxt);
            }
        }
        return cnt == num;
    }
}