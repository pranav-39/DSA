class Solution {
    public double findMedianSortedArrays(int[] num1, int[] num2) {
        if (num1.length > num2.length) return findMedianSortedArrays(num2, num1);
        int len1 = num1.length, len2 = num2.length;
        int lft = 0, rgt = len1;
        while (lft <= rgt) {
            int i1 = (lft + rgt) / 2;
            int i2 = (len1 + len2 + 1) / 2 - i1;
            int maxL1 = (i1 == 0) ? Integer.MIN_VALUE : num1[i1 - 1];
            int minR1 = (i1 == len1) ? Integer.MAX_VALUE : num1[i1];
            int maxL2 = (i2 == 0) ? Integer.MIN_VALUE : num2[i2 - 1];
            int minR2 = (i2 == len2) ? Integer.MAX_VALUE : num2[i2];
            if (maxL1 <= minR2 && maxL2 <= minR1) {
                if ((len1 + len2) % 2 == 0)
                    return (Math.max(maxL1, maxL2) + Math.min(minR1, minR2)) / 2.0;
                else
                    return Math.max(maxL1, maxL2);
            } else if (maxL1 > minR2) rgt = i1 - 1;
            else lft = i1 + 1;
        }
        return 0.0;
    }
}