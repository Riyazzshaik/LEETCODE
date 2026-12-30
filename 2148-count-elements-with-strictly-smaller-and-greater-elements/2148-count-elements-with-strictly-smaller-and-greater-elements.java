class Solution {
    public int countElements(int[] nums) {
        int cnt=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            boolean small=false;
            boolean large=false;
            for(int j=0;j<n;j++){
                if(nums[j]>nums[i])
                    small=true;
                else if(nums[j]<nums[i])
                    large=true;
            }
            if(small && large){
                cnt+=1;
            }
           
        }
         
        return cnt;
    }
}