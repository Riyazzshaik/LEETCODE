import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        
        long option1 = 100_000L * nums[n - 1] * nums[n - 2];  
        long option2 = 100_000L * nums[0] * nums[1];          
        
        long option3 = -100_000L * nums[0] * nums[n - 1];    
        
        return Math.max(option1, Math.max(option2, option3));
    }
}
