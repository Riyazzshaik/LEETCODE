class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int lar=nums[i];
            int small=nums[i];
            for(int j=i;j<nums.length;j++){
                lar=Math.max(lar,nums[j]);
                small=Math.min(small,nums[j]);
                int range=lar-small;
                sum+=range;
            }
        }
        return sum;
    }
}