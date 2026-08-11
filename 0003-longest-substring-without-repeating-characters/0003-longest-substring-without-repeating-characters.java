class Solution {
    public int lengthOfLongestSubstring(String str) {
        int[] pos = new int[128];
        int max = 0;
        for (int lft = 0, rgt = 0; rgt < str.length(); rgt++) {
            lft = Math.max(pos[str.charAt(rgt)], lft);
            max = Math.max(max, rgt - lft + 1);
            pos[str.charAt(rgt)] = rgt + 1;
        }
        return max;
    }
}