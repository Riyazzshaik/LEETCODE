class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int l = 0;
        int h = n - 1;
        int st = -1;
        int en = -1;

        // First occurrence
        while (l <= h) {
            int mid = l + (h - l) / 2;

            if (nums[mid] == target) {
                st = mid;
                h = mid - 1;
            } 
            else if (nums[mid] < target) {
                l = mid + 1;
            } 
            else {
                h = mid - 1;
            }
        }

        // Reset pointers
        l = 0;
        h = n - 1;

        // Last occurrence
        while (l <= h) {
            int mid = l + (h - l) / 2;

            if (nums[mid] == target) {
                en = mid;
                l = mid + 1;
            } 
            else if (nums[mid] < target) {
                l = mid + 1;
            } 
            else {
                h = mid - 1;
            }
        }

        return new int[]{st, en};
    }
}