class Solution {
    private boolean[][][] visited;
    private String s1;
    private String s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.visited = new boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
            return false;
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
            return false;
        }

        if (diff > 0) {
            return j < s2.length() && dfs(i, j + 1, diff - 1);
        }
        if (diff < 0) {
            return i < s1.length() && dfs(i + 1, j, diff + 1);
        }

        return i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0);
    }
}