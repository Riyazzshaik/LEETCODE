class Solution {
    public int singleNonDuplicate(int[] nums) {
        int sum=0;
        int i=0;
        int j=1;
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
         if(nums[n-1]!=nums[n-2]) return nums[n-1];
        while(i<j && j<nums.length){
            if(nums[i]!=nums[j]){
                sum+=nums[i];
                i+=1;
                j+=1;
            }
            else{
                i+=2;
                j+=2;
            }
        }
        return sum;
    }
}