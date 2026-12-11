import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // 1. Earliest match index in t for each prefix s[0..i]
        int[] pref = new int[n];
        Arrays.fill(pref, -1);
        int i = 0, j = 0;
        while (i < n && j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i] = j;
                i++;
            }
            j++;
        }

        // Already a valid subsequence with 0 replacements
        if (i == n) {
            return true;
        }

        // 2. Latest match index in t for each suffix s[i..n-1]
        int[] suff = new int[n];
        Arrays.fill(suff, -1);
        i = n - 1;
        j = m - 1;
        while (i >= 0 && j >= 0) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;
            }
            j--;
        }

        // 3. Try replacing s[k] for each index k
        for (int k = 0; k < n; k++) {
            int leftEnd = (k == 0) ? -1 : pref[k - 1];
            int rightStart = (k == n - 1) ? m : suff[k + 1];

            if ((k > 0 && leftEnd == -1) || (k < n - 1 && rightStart == -1)) {
                continue;
            }

            // Need at least one index in t strictly between leftEnd and rightStart
            if (leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }
}