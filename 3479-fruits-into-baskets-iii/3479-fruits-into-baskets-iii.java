class Solution {
    private int[] tree;

    public int numOfUnplacedFruits(int[] frt, int[] bsk) {
        int len = bsk.length;
        tree = new int[4 * len];
        bld(bsk, 1, 0, len - 1);
        int cnt = 0;
        for (int val : frt) {
            int idx = qry(1, 0, len - 1, val);
            if (idx == -1) cnt++;
            else upd(1, 0, len - 1, idx, 0);
        }
        return cnt;
    }

    private void bld(int[] arr, int node, int st, int ed) {
        if (st == ed) {
            tree[node] = arr[st];
            return;
        }
        int mid = (st + ed) / 2;
        bld(arr, 2 * node, st, mid);
        bld(arr, 2 * node + 1, mid + 1, ed);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    private void upd(int node, int st, int ed, int idx, int val) {
        if (st == ed) {
            tree[node] = val;
            return;
        }
        int mid = (st + ed) / 2;
        if (idx <= mid) upd(2 * node, st, mid, idx, val);
        else upd(2 * node + 1, mid + 1, ed, idx, val);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    private int qry(int node, int st, int ed, int val) {
        if (tree[node] < val) return -1;
        if (st == ed) return st;
        int mid = (st + ed) / 2;
        if (tree[2 * node] >= val) return qry(2 * node, st, mid, val);
        return qry(2 * node + 1, mid + 1, ed, val);
    }
}