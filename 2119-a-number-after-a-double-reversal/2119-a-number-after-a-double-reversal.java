class Solution {
    public boolean isSameAfterReversals(int num) {
        int rev1=check(num);
        int rev2=check(rev1);

        if(rev2==num){
            return true;
        }
        else{
            return false;
        }
    }
    private static int check(int n){
        int rev=0;
        while(n!=0){
            int digit=n%10;
            rev=(rev*10)+digit;
            n/=10;
        }
        return rev;
    }
}