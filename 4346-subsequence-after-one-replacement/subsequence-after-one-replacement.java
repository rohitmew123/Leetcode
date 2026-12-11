
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            left[i] = j;
            j++;
        }

        if (left[n - 1] != -1) return true;

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            right[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int prev = (i == 0) ? -1 : left[i - 1];
            int next = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || prev != -1) &&
                (i == n - 1 || next != -1) &&
                next > prev + 1) {
                return true;
            }
        }

        return false;
    }
}
