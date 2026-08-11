class Solution {
    public String longestPalindrome(String str) {
        if (str == null || str.length() < 1) return "";
        int st = 0, ed = 0;
        for (int idx = 0; idx < str.length(); idx++) {
            int len1 = exp(str, idx, idx);
            int len2 = exp(str, idx, idx + 1);
            int len = Math.max(len1, len2);
            if (len > ed - st) {
                st = idx - (len - 1) / 2;
                ed = idx + len / 2;
            }
        }
        return str.substring(st, ed + 1);
    }

    private int exp(String str, int lft, int rgt) {
        while (lft >= 0 && rgt < str.length() && str.charAt(lft) == str.charAt(rgt)) {
            lft--;
            rgt++;
        }
        return rgt - lft - 1;
    }
}