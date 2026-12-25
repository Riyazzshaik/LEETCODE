class Solution {
    public int numberOfMatches(int n) {
       int played=0;
       int adv=0;
       while(n>1){
        if(n%2==0){
            played+=n/2;
            adv=n/2;
            n=adv;
        }
        else{
            played+=(n-1)/2;
            adv=(n-1)/2 +1;
            n=adv;
        }
       }
       return played;

    }
}