class Solution {
    public boolean isHappy(int n) {
        
        while(n!=1 && n!=4){
            n=check(n);

        }
        return n==1;

    }
    private static int check(int a){
        int sum=0;
        while(a!=0){
            int dig=a%10;
            sum+=dig*dig;
            a/=10;
        }
        return sum;
    }
}