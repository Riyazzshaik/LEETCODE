class Solution {
    public int secondHighest(String s) {
        
        int first=-1;
        int second=-1;
        int n=s.length();
        for(int i=0;i<n;i++){
             char c=s.charAt(i);
             if(Character.isDigit(c)){
               int d=c-'0';
               if(d>first){
                second=first;
                first=d;
               }
               else if(d>second && d<first){
                second=d;
               }
             }
        }
        return second;
    }
}