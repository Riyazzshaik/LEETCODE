class Solution {
    public int maxProduct(int[] nums) {

        int maxProd=nums[0];
        int minprod=nums[0];
        int ans=nums[0];

        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            if(curr<0){

            int temp=maxProd;
            maxProd=minprod;
            minprod=temp;

        }
        maxProd=Math.max(curr,maxProd*curr);
        minprod=Math.min(curr,minprod*curr);
        ans=Math.max(ans,maxProd);
            }
        return ans;
                }
}