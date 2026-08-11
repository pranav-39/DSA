class Solution {
    public int trap(int[] hgt) {
        int lft = 0, rgt = hgt.length - 1;
        int lmx = 0, rmx = 0, sum = 0;
        while (lft < rgt) {
            if (hgt[lft] < hgt[rgt]) {
                if (hgt[lft] >= lmx) lmx = hgt[lft];
                else sum += lmx - hgt[lft];
                lft++;
            } else {
                if (hgt[rgt] >= rmx) rmx = hgt[rgt];
                else sum += rmx - hgt[rgt];
                rgt--;
            }
        }
        return sum;
    }
}