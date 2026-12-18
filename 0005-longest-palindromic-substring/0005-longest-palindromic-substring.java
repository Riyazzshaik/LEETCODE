class Solution {
    public String longestPalindrome(String s) {
        String res = "";

        for (int i = 0; i < s.length(); i++) {
            for (int j = s.length() - 1; j - i + 1 > res.length(); j--) {
                if (isPal(s, i, j)) {
                    res = s.substring(i, j + 1);
                    break;
                }
            }
        }

        return res;
    }

    private boolean isPal(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }
}