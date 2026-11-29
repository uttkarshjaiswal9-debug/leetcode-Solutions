class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        boolean[] ans = new boolean[requests.length];

        for (int k = 0; k < requests.length; k++) {
            int a = find(p, requests[k][0]), b = find(p, requests[k][1]);
            if (a == b) {
                ans[k] = true;
                continue;
            }
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(p, r[0]), y = find(p, r[1]);
                if ((x == a && y == b) || (x == b && y == a)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                p[a] = b;
                ans[k] = true;
            }
        }
        return ans;
    }

    int find(int[] p, int x) {
        if (p[x] != x) p[x] = find(p, p[x]);
        return p[x];
    }
}