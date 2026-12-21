class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int m, n;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        m = s1.length();
        n = s2.length();

        memo = new Boolean[m + 1][n + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }

        if (diff < -1000 || diff > 1000) {
            return false;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean ans = false;

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < m && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < n && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && diff > 0 && j < n
                && Character.isLetter(s2.charAt(j))) {
            ans = dfs(i, j + 1, diff - 1);
        }

        if (!ans && diff < 0 && i < m
                && Character.isLetter(s1.charAt(i))) {
            ans = dfs(i + 1, j, diff + 1);
        }

        if (!ans && diff == 0 && i < m && j < n
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(i + 1, j + 1, 0);
        }

        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}