class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];
            if (active == 0) {
                count++;
                for (int j = i + 1; j < Math.min(n, i + 3); j++) {
                    active += diff[j];
                }
                i += 3;
            } else {
                i++;
            }
        }

        return count;
    }
}