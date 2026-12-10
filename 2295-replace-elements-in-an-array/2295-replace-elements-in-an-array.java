class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int[] opr : operations) {
            int idx = pos.get(opr[0]); 
            nums[idx] = opr[1];
            pos.remove(opr[0]);
            pos.put(opr[1], idx);      
        }

        return nums;
    }
}