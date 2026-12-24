class Solution {
    public int numberOfCuts(int n) {
        if(n==1){
            return 0;
        }
     int min=0;
     if(n%2==0){
        min=n/2;
     }
     else{
        min=n;
     }
    return min;
    }
}