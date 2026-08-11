import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] itv) {
        if (itv.length <= 1) return itv;
        Arrays.sort(itv, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        int[] cur = itv[0];
        res.add(cur);
        for (int[] next : itv) {
            if (next[0] <= cur[1]) cur[1] = Math.max(cur[1], next[1]);
            else {
                cur = next;
                res.add(cur);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}