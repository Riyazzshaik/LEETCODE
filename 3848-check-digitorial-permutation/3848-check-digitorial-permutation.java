class Solution {
    public boolean isDigitorialPermutation(int n) {
    int org=n;
     int sum=0;
     int[] cnt=new int[10];
     while(n!=0){
        int dig=n%10;
        cnt[dig]++;
        int f=factorial(dig);
        n/=10;
        sum+=f;
     }
    while(sum!=0){
        int dig=sum%10;
        cnt[dig]--;
        sum/=10;
    }
    for(int c:cnt){
        if(c!=0){
            return false;
        }
    }
    return true;
    }
    private static int factorial(int a){
        int fact=1;
        for(int i=1;i<=a;i++){
            fact*=i;
        }
        return fact;

    }
}