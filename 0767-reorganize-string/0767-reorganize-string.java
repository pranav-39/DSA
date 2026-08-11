class Solution {
    public String reorganizeString(String str) {
        int[] cnt = new int[26];
        for (char ch : str.toCharArray()) cnt[ch - 'a']++;
        int max = 0, chr = 0;
        for (int idx = 0; idx < 26; idx++) {
            if (cnt[idx] > max) {
                max = cnt[idx];
                chr = idx;
            }
        }
        if (max > (str.length() + 1) / 2) return "";
        char[] res = new char[str.length()];
        int idx = 0;
        while (cnt[chr] > 0) {
            res[idx] = (char) (chr + 'a');
            idx += 2;
            cnt[chr]--;
        }
        for (int i = 0; i < 26; i++) {
            while (cnt[i] > 0) {
                if (idx >= res.length) idx = 1;
                res[idx] = (char) (i + 'a');
                idx += 2;
                cnt[i]--;
            }
        }
        return new String(res);
    }
}