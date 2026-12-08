class Solution {
    public int minimumAverageDifference(int[] nums) {
        long Mindif = Long.MAX_VALUE;
        int Minidx = 0;

        long totalSum = 0;
        for (int x : nums) {
            totalSum += x;
        }

        long sum1 = 0;
        for (int i = 0; i < nums.length; i++) {
            int firstn = i + 1;
            sum1 += nums[i];
            long avg1 = sum1 / firstn;

            int lastn = nums.length - i - 1;
            long sum2 = totalSum - sum1;
            long avg2 = (lastn == 0) ? 0 : (sum2 / lastn);

            long dif = Math.abs(avg1 - avg2);

            if (dif < Mindif) {
                Mindif = dif;
                Minidx = i;
            }
        }

        return Minidx;
    }
}