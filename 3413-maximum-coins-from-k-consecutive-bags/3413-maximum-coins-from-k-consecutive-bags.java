import java.util.Arrays;

class Solution {
    public long maximumCoins(int[][] cns, int k) {
        Arrays.sort(cns, (a, b) -> Integer.compare(a[0], b[0]));
        int len = cns.length;
        long max = 0, sum = 0;
        long[] pref = new long[len + 1];
        for (int i = 0; i < len; i++) {
            pref[i + 1] = pref[i] + (long) (cns[i][1] - cns[i][0] + 1) * cns[i][2];
        }
        for (int lft = 0, rgt = 0; lft < len; lft++) {
            while (rgt < len && cns[rgt][1] <= cns[lft][0] + k - 1) rgt++;
            long cur = pref[rgt] - pref[lft];
            if (rgt < len && cns[rgt][0] <= cns[lft][0] + k - 1) {
                cur += (long) (cns[lft][0] + k - 1 - cns[rgt][0] + 1) * cns[rgt][2];
            }
            max = Math.max(max, cur);
        }
        for (int lft = 0, rgt = 0; rgt < len; rgt++) {
            while (cns[lft][1] < cns[rgt][1] - k + 1) lft++;
            long cur = pref[rgt + 1] - pref[lft];
            if (cns[lft][0] < cns[rgt][1] - k + 1) {
                cur -= (long) (cns[rgt][1] - k + 1 - cns[lft][0]) * cns[lft][2];
            }
            max = Math.max(max, cur);
        }
        return max;
    }
}