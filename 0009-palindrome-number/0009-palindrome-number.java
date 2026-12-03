class Solution {
    public boolean isPalindrome(int x) {
        int z=x;
        int rem=0;
        while(x>0){
       int digit= x%10;
       rem=rem*10+digit;
       x=x/10;
        }
        if(z==rem){
            return true;
        }
        return false;
    }
}