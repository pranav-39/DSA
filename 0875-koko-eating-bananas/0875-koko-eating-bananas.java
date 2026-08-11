class Solution {
    public int minEatingSpeed(int[] pil, int h) {
        int lft = 1, rgt = 0;
        for (int val : pil) rgt = Math.max(rgt, val);
        while (lft < rgt) {
            int mid = lft + (rgt - lft) / 2;
            int hrs = 0;
            for (int val : pil) hrs += (val + mid - 1) / mid;
            if (hrs <= h) rgt = mid;
            else lft = mid + 1;
        }
        return lft;
    }
}